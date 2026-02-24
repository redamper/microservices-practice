package com.epam.danylokubota.services.clients;

import java.io.IOException;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.epam.danylokubota.dtos.SongMetadataDto;

@FeignClient(value = "song-service", path = "/songs")
public interface SongServiceClient {
    
    @GetMapping("/{id}")
    SongMetadataDto getSongById(@PathVariable Long id);


    @Retryable(includes = IOException.class, delay = 2000L, multiplier = 1.5)
    @PostMapping
    SongMetadataDto saveMetadata(@RequestBody SongMetadataDto dto);

}
