package com.epam.danylokubota.controllers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.services.ResourceService;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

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
        when(resourceService.getById("1")).thenReturn(new ResourceDto(1L, new byte[] {1,2}));
        ResponseEntity<byte[]> resp = controller.getById("1");
        assertArrayEquals(new byte[] {1,2}, resp.getBody());
    }

    @Test
    void saveResource_returnsDto() {
        when(resourceService.saveResource(any())).thenReturn(new ResourceDto(3L, null));
        ResponseEntity<ResourceDto> resp = controller.saveResource(new byte[] {9});
        assertNotNull(resp.getBody());
        assertEquals(3L, resp.getBody().getId());
    }

    @Test
    void deleteResources_forwardsToService() {
        when(resourceService.deleteResources("1,2")).thenReturn(Map.of("ids", java.util.List.of(1L,2L)));
        var resp = controller.deleteResources("1,2");
        assertTrue(resp.getBody().containsKey("ids"));
    }
}
