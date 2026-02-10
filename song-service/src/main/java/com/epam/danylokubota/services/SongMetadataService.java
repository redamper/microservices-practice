package com.epam.danylokubota.services;

import java.util.Map;

import com.epam.danylokubota.dtos.SongMetadataDto;

public interface SongMetadataService {
    SongMetadataDto findById(String id);
    SongMetadataDto saveSongMetadata(SongMetadataDto dto);
    Map<String, Object> deleteByIds(String ids);
}
