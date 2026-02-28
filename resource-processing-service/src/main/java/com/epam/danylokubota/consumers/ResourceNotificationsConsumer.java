package com.epam.danylokubota.consumers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.services.ResourceParsingService;
import com.epam.danylokubota.services.StatusNotificationService;
import com.epam.danylokubota.services.clients.ResourceServiceClient;
import com.epam.danylokubota.services.clients.SongServiceClient;

import lombok.AllArgsConstructor;


@Component
@AllArgsConstructor
public class ResourceNotificationsConsumer {

    private ResourceServiceClient resourceServiceClient;
    private SongServiceClient songServiceClient;
    private ResourceParsingService resourceParsingService;
    private StatusNotificationService statusNotificationService;

    @RabbitListener(queues = "resources.created")
    public void listenToResourceCreation(ResourceDto dto) {
        var resourceData = resourceServiceClient.getResourceById(dto.id());
        var songMetadataDto = resourceParsingService.parseResourceMetadata(dto.id(), resourceData);
        songServiceClient.saveMetadata(songMetadataDto);
        statusNotificationService.notifyResourceProcessed(dto.id());
    }
    
}
