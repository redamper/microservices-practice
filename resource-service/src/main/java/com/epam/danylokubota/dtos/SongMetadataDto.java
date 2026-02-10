package com.epam.danylokubota.dtos;

public record SongMetadataDto(
        Long id,
        String name,
        String album,
        String duration,
        String artist,
        String year) {

}
