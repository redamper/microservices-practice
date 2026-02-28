package com.epam.danylokubota.services;

import java.util.Map;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.models.Resource;

public interface ResourceService {
    
    ResourceDto saveResource(byte[] resourceData);
    ResourceDto getById(String id);
    Map<String, Object> deleteResources(String id);
    Resource saveResource(Resource resource);

}
