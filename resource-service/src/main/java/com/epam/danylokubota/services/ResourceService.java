package com.epam.danylokubota.services;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.epam.danylokubota.dtos.ResourceDto;

public interface ResourceService {
    
    ResourceDto saveResource(MultipartFile resourceData);
    ResourceDto saveResource(byte[] resourceData);
    ResourceDto getById(String id);
    Map<String, Object> deleteResources(String id);

}
