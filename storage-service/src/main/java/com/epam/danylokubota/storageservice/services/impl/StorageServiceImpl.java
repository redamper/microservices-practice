package com.epam.danylokubota.storageservice.services.impl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.epam.danylokubota.storageservice.dtos.StorageDto;
import com.epam.danylokubota.storageservice.repositories.StorageRepository;
import com.epam.danylokubota.storageservice.services.StorageDtoModelMapper;
import com.epam.danylokubota.storageservice.services.StorageService;
import com.epam.danylokubota.storageservice.utils.StorageType;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StorageServiceImpl implements StorageService {

    private static final String PARSE_ERROR = "%s is not a number";

    private StorageRepository repository;
    private StorageDtoModelMapper mapper;

    @Override
    public List<StorageDto> getAllStorages() {
        return StreamSupport.stream(repository.findAll().spliterator(), true)
                .map(mapper::convertToDto)
                .toList();
    }

    @Override
    public StorageDto getStorageById(String id) {
        return mapper.convertToDto(repository.findById(safelyParse(id, PARSE_ERROR)).orElse(null));
    }

    @Override
    public StorageDto saveStorage(StorageDto dto) {
        var entity = repository.save(mapper.convertToEntity(dto));
        return new StorageDto(entity.getId(), null, null, null);
    }

    @Override
    public List<String> deleteById(String ids) {
        var toDelete = Arrays.stream(ids.split(","))
                .map(id -> safelyParse(id, PARSE_ERROR))
                .filter(repository::existsById)
                .toList();

        repository.deleteAllById(toDelete);
        return toDelete.stream()
                .map(Object::toString)
                .toList();
    }

    @Override
    public List<StorageDto> getStorageByType(StorageType type) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStorageByType'");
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
