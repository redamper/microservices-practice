package com.epam.danylokubota.controllers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.services.ResourceService;

class ResourceRestControllerTest {

    private ResourceService resourceService;
    private ResourceRestController controller;

    @BeforeEach
    void setUp() {
        resourceService = mock(ResourceService.class);
        controller = new ResourceRestController(resourceService);
    }

    @Test
    void getById_returnsBytes() {
        when(resourceService.getById("1")).thenReturn(new ResourceDto(1L, "resourceName", new byte[] { 1, 2 }));
        ResponseEntity<byte[]> resp = controller.getById("1");
        assertArrayEquals(new byte[] { 1, 2 }, resp.getBody());
    }

    @Test
    void saveResource_returnsDto() {
        when(resourceService.saveResource(any(byte[].class))).thenReturn(new ResourceDto(3L, "resourceName", null));
        ResponseEntity<ResourceDto> resp = controller.saveResource(new byte[] { 9 });
        assertNotNull(resp.getBody());
        assertEquals(3L, resp.getBody().getId());
    }

    @Test
    void deleteResources_forwardsToService() {
        when(resourceService.deleteResources("1,2")).thenReturn(Map.of("ids", java.util.List.of(1L, 2L)));
        var resp = controller.deleteResources("1,2");
        assertTrue(resp.getBody().containsKey("ids"));
    }
}
