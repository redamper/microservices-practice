package com.epam.danylokubota.services.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.epam.danylokubota.dtos.StorageDto;
import com.epam.danylokubota.services.clients.resilience.FallbackStorageServiceClient;


@FeignClient(value = "storage-service", path = "/storages", fallback = FallbackStorageServiceClient.class)
public interface StorageServiceClient {
    //todo add command line runner to check fallback bucket and process resources from it inside storage service
    @GetMapping
    public List<StorageDto> getAll();

}
