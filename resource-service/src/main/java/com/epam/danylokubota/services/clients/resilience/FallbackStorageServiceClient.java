package com.epam.danylokubota.services.clients.resilience;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.epam.danylokubota.dtos.StorageDto;
import com.epam.danylokubota.services.clients.StorageServiceClient;
import com.epam.danylokubota.utils.StorageType;

@Component
public class FallbackStorageServiceClient implements StorageServiceClient {

    @Value("${app.circuitbreaker.fallback-s3-bucket-name-prod}")
    private String fallbackBucketName;

    @Value("${app.circuitbreaker.fallback-s3-bucket-name-stage}")
    private String fallbackBucketNameStage;

    @Override
    public List<StorageDto> getAll() {
        return List.of(
                new StorageDto(1l, "/fallback-path", fallbackBucketNameStage, StorageType.STAGING),
                new StorageDto(2l, "/fallback-path", fallbackBucketName, StorageType.PRODUCTION));
    }

}
