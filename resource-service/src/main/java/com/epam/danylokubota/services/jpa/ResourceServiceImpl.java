package com.epam.danylokubota.services.jpa;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.tika.Tika;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.mp3.Mp3Parser;
import org.springframework.stereotype.Service;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.dtos.SongMetadataDto;
import com.epam.danylokubota.exceptions.ResourceNotFoundException;
import com.epam.danylokubota.models.Resource;
import com.epam.danylokubota.repositories.ResourceRepository;
import com.epam.danylokubota.services.ResourceNotificationService;
import com.epam.danylokubota.services.ResourceService;
import com.epam.danylokubota.services.SavingService;
import com.epam.danylokubota.services.clients.SongServiceClient;
import com.epam.danylokubota.services.clients.StorageServiceClient;
import com.epam.danylokubota.utils.StorageType;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ResourceServiceImpl implements ResourceService {

    private static final String MP3_PARSE_EXCEPTION_MESSAGE = "Invalid file format: application/json. Only MP3 files are allowed";
    private static final String ID_VALIDATION_MESSAGE_GET = "Invalid value '%s' for ID. Must be a positive integer";
    private static final String ID_VALIDATION_MESSAGE_DELETE = "Invalid ID format: '%s'. Only positive integers are allowed";

    private final ResourceRepository resourceRepository;
    private final SongServiceClient songServiceClient;
    private final SavingService savingService;
    private final ResourceNotificationService notificationService;
    private final StorageServiceClient storageServiceClient;

    private final Mp3Parser parser = new Mp3Parser();
    private final Tika tika = new Tika();

    @Override
    public ResourceDto getById(String idStr) {
        Long id = safelyParse(idStr, ID_VALIDATION_MESSAGE_GET);
        if (!resourceRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    String.format("Resource with ID=%d not found", id));
        }
        var entity = resourceRepository.findById(id)
                .orElse(null);
        var bucketName = storageServiceClient.getAll().stream()
                .filter(storage -> entity.getStorageType().equals(storage.storageType()))
                .findAny()
                .map(dto -> dto.bucket())
                .orElse(null);

        return new ResourceDto(entity.getId(), entity.getResourceName(),
                savingService.getFile(entity.getResourceName(), bucketName));
    }

    @Override
    public Map<String, Object> deleteResources(String id) {
        if (id.length() > 200) {
            throw new IllegalArgumentException(String
                    .format("CSV string is too long: received %d characters, maximum allowed is 200", id.length()));
        }
        var ids = Arrays.stream(id.split(","))
                .map(idStr -> safelyParse(idStr, ID_VALIDATION_MESSAGE_DELETE))
                .filter(resourceRepository::existsById)
                .toList();

        resourceRepository.deleteAllById(ids);
        songServiceClient.deleteAllById(id);

        var result = new HashMap<String, Object>();
        result.put("ids", ids);
        return result;
    }

    private SongMetadataDto builMetadataDto(Long id, Metadata metadata) {
        var duration = Duration.ofSeconds((long) Double.parseDouble(metadata.get("xmpDM:duration")));
        var formattedDuration = String.format("%02d:%02d",
                duration.toMinutes(),
                duration.getSeconds() % 60);
        return new SongMetadataDto(
                id,
                metadata.get("dc:title"),
                metadata.get("xmpDM:album"),
                formattedDuration,
                metadata.get("xmpDM:artist"),
                metadata.get("xmpDM:releaseDate")

        );
    }

    @Override
    public ResourceDto saveResource(byte[] resourceData) {
        var entity = new Resource();
        var resourceName = UUID.randomUUID().toString();
        var storageData = storageServiceClient.getAll().stream()
                .filter(storage -> StorageType.STAGING.equals(storage.storageType()))
                .findAny()
                .orElse(null);
        entity.setResourceName(savingService.saveFile(resourceData, storageData.bucket(), resourceName));

        var savedEntity = resourceRepository.save(entity);

        var dto = new ResourceDto(savedEntity.getId(), resourceName, null);
        notificationService.notifyResourceCreated(dto);

        return dto;
    }

    // @Override
    // public ResourceDto saveResource(byte[] resourceData) {
    // var entity = new Resource();

    // Metadata metadata = new Metadata();
    // try {
    // if (!isMp3(resourceData)) {
    // throw new Mp3ParseException(MP3_PARSE_EXCEPTION_MESSAGE);
    // }
    // BodyContentHandler handler = new BodyContentHandler();
    // ParseContext pcontext = new ParseContext();
    // ByteArrayInputStream stream = new ByteArrayInputStream(resourceData);
    // parser.parse(stream, handler, metadata, pcontext);

    // var resourceName = UUID.randomUUID().toString();
    // entity.setResourceName(savingService.saveFile(resourceData, resourceName));
    // } catch (IOException | SAXException | TikaException e) {
    // throw new Mp3ParseException(MP3_PARSE_EXCEPTION_MESSAGE);
    // }

    // var savedEntity = resourceRepository.save(entity);

    // songServiceClient.saveMetadata(builMetadataDto(savedEntity.getId(),
    // metadata));

    // return new ResourceDto(savedEntity.getId(), null);
    // }

    private boolean isMp3(byte[] data) {
        try {
            String mediaType = tika.detect(data);
            return mediaType != null && mediaType.equals("audio/mpeg");
        } catch (Exception e) {
            return false;
        }
    }

    private Long safelyParse(String idStr, String errorMessage) {
        try {
            var value = Long.parseLong(idStr);
            if (value < 1) {
                throw new IllegalArgumentException(
                        String.format(errorMessage, idStr));
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    String.format(errorMessage, idStr));
        }
    }

    @Override
    public Resource saveResource(Resource resource) {
        return resourceRepository.save(resource);
    }
}
