package com.epam.danylokubota.services;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.dtos.SongMetadataDto;

public interface ResourceParsingService {
    SongMetadataDto parseResourceMetadata(Long id, byte[] songData);
}