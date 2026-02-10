package com.epam.danylokubota.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.exceptions.Mp3ParseException;
import com.epam.danylokubota.exceptions.ResourceNotFoundException;
import com.epam.danylokubota.services.ResourceService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/resources")
public class ResourceRestController {

    private ResourceService resourceService;

    public ResourceRestController(@Autowired ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping(value = "/{id}", produces = "audio/mpeg")
    public ResponseEntity<byte[]> getById(@PathVariable String id) {
        return ResponseEntity.ok(resourceService.getById(id).getSongData());
    }

    @PostMapping
    public ResponseEntity<ResourceDto> saveResource(@RequestBody byte[] resourceData) {
        var dto = resourceService.saveResource(resourceData);
        // var uri = ServletUriComponentsBuilder.fromCurrentRequest()
        // .path("/{id}")
        // .buildAndExpand(dto.getId())
        // .toUri();
        // expecting 200 is questionable
        return ResponseEntity.ok().body(dto);
    }

    // @PostMapping
    // public ResponseEntity<ResourceDto> saveResource(@RequestParam MultipartFile
    // resourceData) {
    // var dto = resourceService.saveResource(resourceData);
    // var uri = ServletUriComponentsBuilder.fromCurrentRequest()
    // .path("/{id}")
    // .buildAndExpand(dto.getId())
    // .toUri();
    // return ResponseEntity.created(uri).body(dto);
    // }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> deleteResources(@RequestParam String id) {
        return ResponseEntity.ok(resourceService.deleteResources(id));
    }

}
