package com.epam.danylokubota.storageservice.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.epam.danylokubota.storageservice.dtos.StorageDto;
import com.epam.danylokubota.storageservice.services.StorageService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/storages")
@AllArgsConstructor
public class StorageController {

    private StorageService storageService;

    @GetMapping
    public List<StorageDto> getAll() {
        return storageService.getAllStorages();
    }

    @PostMapping
    public ResponseEntity<StorageDto> postMethodName(@Valid @RequestBody StorageDto dto) {
        return ResponseEntity.ok(storageService.saveStorage(dto));
    }

    @DeleteMapping
    public ResponseEntity<List<String>> deleteByIds(@RequestParam String ids) {
        return ResponseEntity.ok(storageService.deleteById(ids));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StorageDto> getMethodName(@PathVariable String id) {
        return ResponseEntity.ok(storageService.getStorageById(id));
    }

}
