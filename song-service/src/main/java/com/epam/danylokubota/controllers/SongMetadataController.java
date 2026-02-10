package com.epam.danylokubota.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.epam.danylokubota.dtos.SongMetadataDto;
import com.epam.danylokubota.exceptions.SongNotFoundException;
import com.epam.danylokubota.services.SongMetadataService;

import jakarta.validation.Valid;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/songs")
public class SongMetadataController {

    private SongMetadataService songMetadataService;

    public SongMetadataController(@Autowired SongMetadataService songMetadataService) {
        this.songMetadataService = songMetadataService;
    }

    @GetMapping("/{id}")
    public SongMetadataDto getById(@PathVariable String id) {
        return songMetadataService.findById(id);
    }

    @PostMapping
    public ResponseEntity<SongMetadataDto> postMethodName(@Valid @RequestBody SongMetadataDto dto) {
        var savedDto = songMetadataService.saveSongMetadata(dto);
        
        return ResponseEntity.ok().body(savedDto);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> deleteByIds(@RequestParam String id) {
        var body = songMetadataService.deleteByIds(id);
        return ResponseEntity.ok(body);
    }



}
