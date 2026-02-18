package com.epam.danylokubota.services.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.epam.danylokubota.dtos.SongMetadataDto;

@FeignClient(value = "song-service", path = "/songs")
public interface SongServiceClient {
    @GetMapping("/{id}")
    SongMetadataDto getSongById(@PathVariable Long id);

    @PostMapping
    SongMetadataDto saveMetadata(@RequestBody SongMetadataDto dto);

    @DeleteMapping
    void deleteAllById(@RequestParam String id);
}
