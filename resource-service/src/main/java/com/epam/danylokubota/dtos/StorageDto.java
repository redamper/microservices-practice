package com.epam.danylokubota.dtos;

import com.epam.danylokubota.utils.StorageType;

public record StorageDto(Long id, String path, String bucket, StorageType storageType) {
    
}
