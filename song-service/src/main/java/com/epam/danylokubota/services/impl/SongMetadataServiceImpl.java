package com.epam.danylokubota.services.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.epam.danylokubota.dtos.SongMetadataDto;
import com.epam.danylokubota.exceptions.SongAlreadyExistsException;
import com.epam.danylokubota.exceptions.SongNotFoundException;
import com.epam.danylokubota.models.SongMetadata;
import com.epam.danylokubota.repositories.SongMetadataRepository;
import com.epam.danylokubota.services.SongMetadataService;

@Service
public class SongMetadataServiceImpl implements SongMetadataService {

    private static final String ID_VALIDATION_MESSAGE_GET = "Invalid value '%s' for ID. Must be a positive integer";
    private static final String ID_VALIDATION_MESSAGE_DELETE = "Invalid ID format: '%s'. Only positive integers are allowed";

    private SongMetadataRepository repository;

    public SongMetadataServiceImpl(@Autowired SongMetadataRepository repository) {
        this.repository = repository;
    }

    @Override
    public SongMetadataDto findById(String idStr) {
        var id = safelyParse(idStr, ID_VALIDATION_MESSAGE_GET);
        if (!repository.existsById(id)) {
            throw new SongNotFoundException(String.format("Song metadata for ID=%d not found", id));
        }
        var entity = repository.findById(id).orElse(null);

        return convertToDto(entity);
    }

    @Override
    public SongMetadataDto saveSongMetadata(SongMetadataDto dto) {
        if (dto.getId() != null && repository.existsById(dto.getId())) {
            throw new SongAlreadyExistsException(
                    String.format("Metadata for resource ID=%d already exists", dto.getId()));
        }
        var entity = convertToEntity(dto);

        var savedEntity = repository.save(entity);
        var responseDto = new SongMetadataDto(savedEntity.getId(), null, null, null, null, null);
        return responseDto;
    }

    @Override
    public Map<String, Object> deleteByIds(String id) {
        if (id.length() > 200) {
            throw new IllegalArgumentException(String
                    .format("CSV string is too long: received %d characters, maximum allowed is 200", id.length()));
        }
        var ids = Arrays.stream(id.split(","))
                .map(idStr -> safelyParse(idStr, ID_VALIDATION_MESSAGE_DELETE))
                .filter(repository::existsById)
                .toList();

        repository.deleteAllById(ids);

        var result = new HashMap<String, Object>();
        result.put("ids", ids);
        return result;
    }

    private SongMetadataDto convertToDto(SongMetadata entity) {
        return new SongMetadataDto(entity.getId(), entity.getName(), entity.getAlbum(), entity.getDuration(),
                entity.getArtist(), entity.getYear());
    }

    private SongMetadata convertToEntity(SongMetadataDto dto) {
        return new SongMetadata(dto.getId(), dto.getName(), dto.getArtist(), dto.getAlbum(), dto.getYear(),
                dto.getDuration());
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

}
