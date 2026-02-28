package com.epam.danylokubota.storageservice.services;

import java.util.List;

import com.epam.danylokubota.storageservice.dtos.StorageDto;
import com.epam.danylokubota.storageservice.utils.StorageType;

public interface StorageService {
    List<StorageDto> getAllStorages();
    StorageDto getStorageById(String id);
    StorageDto saveStorage(StorageDto dto);
    List<String> deleteById(String ids);
    List<StorageDto> getStorageByType(StorageType type);
}
