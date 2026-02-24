package com.epam.danylokubota.services.rabbitmq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.services.ResourceNotificationService;

@Service
public class RabbitMqResourceNotificationService implements ResourceNotificationService{

    private RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;
    @Value("${app.rabbitmq.created-queue}")
    private String createdQueueName;

    public RabbitMqResourceNotificationService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void notifyResourceCreated(ResourceDto resourceDto) {
        rabbitTemplate.convertAndSend(exchangeName, createdQueueName, resourceDto);
    }
    
}
