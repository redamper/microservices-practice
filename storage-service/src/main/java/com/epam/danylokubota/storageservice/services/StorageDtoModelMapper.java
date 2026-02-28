package com.epam.danylokubota.storageservice.services;

import org.mapstruct.Mapper;

import com.epam.danylokubota.storageservice.dtos.StorageDto;
import com.epam.danylokubota.storageservice.models.Storage;

@Mapper(componentModel = "spring")
public interface StorageDtoModelMapper {
    StorageDto convertToDto(Storage storage);

    Storage convertToEntity(StorageDto dto);
}
