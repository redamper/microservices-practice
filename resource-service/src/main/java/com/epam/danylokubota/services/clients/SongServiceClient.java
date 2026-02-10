package com.epam.danylokubota.services.clients;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import com.epam.danylokubota.dtos.SongMetadataDto;

@HttpExchange("${app.client.song-service.url}")
public interface SongServiceClient {
    @GetExchange("/{id}")
    SongMetadataDto getSongById(@PathVariable Long id);

    @PostExchange
    SongMetadataDto saveMetadata(@RequestBody SongMetadataDto dto);

    @DeleteExchange
    void deleteAllById(@RequestParam String id);
}
