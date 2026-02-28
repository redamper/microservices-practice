package com.epam.danylokubota.storageservice.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.epam.danylokubota.storageservice.models.Storage;

@Repository
public interface StorageRepository extends CrudRepository<Storage, Long>{
    
}
