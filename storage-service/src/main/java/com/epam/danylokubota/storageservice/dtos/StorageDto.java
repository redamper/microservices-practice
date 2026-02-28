package com.epam.danylokubota.storageservice.dtos;

import com.epam.danylokubota.storageservice.utils.StorageType;

public record StorageDto(Long id, String path, String bucket, StorageType storageType) {
    
}
