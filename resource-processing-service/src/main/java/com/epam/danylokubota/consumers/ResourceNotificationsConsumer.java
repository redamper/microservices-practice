package com.epam.danylokubota.consumers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.services.ResourceParsingService;
import com.epam.danylokubota.services.clients.ResourceServiceClient;
import com.epam.danylokubota.services.clients.SongServiceClient;


@Component
public class ResourceNotificationsConsumer {

    private ResourceServiceClient resourceServiceClient;
    private SongServiceClient songServiceClient;
    private ResourceParsingService resourceParsingService;


    public ResourceNotificationsConsumer(ResourceServiceClient resourceServiceClient, SongServiceClient songServiceClient, ResourceParsingService resourceParsingService) {
        this.resourceServiceClient = resourceServiceClient;
        this.songServiceClient = songServiceClient;
        this.resourceParsingService = resourceParsingService;
    }

    @RabbitListener(queues = "resources.created")
    public void listenToResourceCreation(ResourceDto initialResourceDto) {
        var resourceDto = resourceServiceClient.getResourceById(initialResourceDto.id());
        var songMetadataDto = resourceParsingService.parseResourceMetadata(initialResourceDto.id(), resourceDto);
        songServiceClient.saveMetadata(songMetadataDto);
    }
    
}
