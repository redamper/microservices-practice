package com.epam.danylokubota.consumers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.epam.danylokubota.models.Resource;
import com.epam.danylokubota.services.ResourceService;
import com.epam.danylokubota.services.SavingService;
import com.epam.danylokubota.services.clients.StorageServiceClient;
import com.epam.danylokubota.utils.StorageType;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ResourceParsingCompleteConsimer {

    private ResourceService resourceService;
    private SavingService savingService;
    private StorageServiceClient storageServiceClient;

    @RabbitListener(queues = "resources.processed")
    public void listenToParsingComplete(String id) {
        System.out.println("PROCESSED STARTED ASDASDASDASDASDASDASDASDASD");
        var resourceDto = resourceService.getById(id);
        var storages = storageServiceClient.getAll();
        var stagingStorage = storages.stream()
                .filter(storage -> StorageType.STAGING.equals(storage.storageType()))
                .findAny()
                .orElse(null);
        var prodStorage = storages.stream()
                .filter(storage -> StorageType.PRODUCTION.equals(storage.storageType()))
                .findAny()
                .orElse(null);
        System.out.println(String.format("SAVING TO %s", prodStorage.bucket()));
        savingService.saveFile(resourceDto.getSongData(), prodStorage.bucket(), resourceDto.getResourceName());
        savingService.removeFile(stagingStorage.bucket(), resourceDto.getResourceName());

        var entity = new Resource(Long.parseLong(id), resourceDto.getResourceName(), StorageType.PRODUCTION);
        resourceService.saveResource(entity);
        System.out.println("PROCESSED DONE ASDASDASDASDASDASDASDASDASD");

    }
}
