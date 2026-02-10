package com.epam.danylokubota.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.epam.danylokubota.models.SongMetadata;

@Repository
public interface SongMetadataRepository extends CrudRepository<SongMetadata, Long>{
    
}
