package com.epam.danylokubota.services.jpa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.exceptions.ResourceNotFoundException;
import com.epam.danylokubota.models.Resource;
import com.epam.danylokubota.repositories.ResourceRepository;
import com.epam.danylokubota.services.ResourceNotificationService;
import com.epam.danylokubota.services.SavingService;
import com.epam.danylokubota.services.clients.SongServiceClient;
import com.epam.danylokubota.services.clients.StorageServiceClient;

class ResourceServiceImplTest {

    private ResourceRepository repository;
    private SongServiceClient songClient;
    private StorageServiceClient storageServiceClient;
    private SavingService savingService;
    private ResourceNotificationService notificationService;
    private ResourceServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(ResourceRepository.class);
        songClient = mock(SongServiceClient.class);
        storageServiceClient = mock(StorageServiceClient.class);
        savingService = mock(SavingService.class);
        notificationService = mock(ResourceNotificationService.class);

        service = new ResourceServiceImpl(repository, songClient, savingService, notificationService, storageServiceClient);
    }

    @Test
    void getById_whenExists_returnsResourceDtoWithData() {
        var entity = new Resource();
        entity.setId(1L);
        entity.setResourceName("res-name");

        when(repository.existsById(1L)).thenReturn(true);
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(savingService.getFile("res-name")).thenReturn(new byte[] {1,2,3});

        var dto = service.getById("1");

        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertArrayEquals(new byte[] {1,2,3}, dto.getSongData());
    }

    @Test
    void getById_whenMissing_throwsNotFound() {
        when(repository.existsById(2L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.getById("2"));
    }

    @Test
    void saveResource_savesAndNotifies() {
        var saved = new Resource();
        saved.setId(5L);
        saved.setResourceName("some-name");

        when(savingService.saveFile(any(), anyString())).thenReturn("some-name");
        when(repository.save(any())).thenReturn(saved);

        var dto = service.saveResource(new byte[] {9,9});

        assertEquals(5L, dto.getId());
        verify(notificationService, times(1)).notifyResourceCreated(any(ResourceDto.class));
    }

    @Test
    void deleteResources_filtersAndDeletesAndCallsSongClient() {
        when(repository.existsById(1L)).thenReturn(true);
        when(repository.existsById(2L)).thenReturn(false);

        var result = service.deleteResources("1,2");

        assertTrue(result.containsKey("ids"));
        var ids = (List<Long>) result.get("ids");
        assertEquals(1, ids.size());
        assertEquals(1L, ((Number)ids.get(0)).longValue());

        verify(repository, times(1)).deleteAllById(ids);
        verify(songClient, times(1)).deleteAllById("1,2");
    }

    @Test
    void deleteResources_whenCsvTooLong_throws() {
        var longCsv = "x".repeat(201);
        assertThrows(IllegalArgumentException.class, () -> service.deleteResources(longCsv));
    }

}
