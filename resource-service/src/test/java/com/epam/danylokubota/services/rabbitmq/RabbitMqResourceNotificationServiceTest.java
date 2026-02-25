package com.epam.danylokubota.services.rabbitmq;

import static org.mockito.Mockito.*;

import com.epam.danylokubota.dtos.ResourceDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

class RabbitMqResourceNotificationServiceTest {

    private RabbitTemplate rabbitTemplate;
    private RabbitMqResourceNotificationService service;

    @BeforeEach
    void setUp() {
        rabbitTemplate = mock(RabbitTemplate.class);
        service = new RabbitMqResourceNotificationService(rabbitTemplate);
    }

    @Test
    void notifyResourceCreated_sendsMessage() {
        var dto = new ResourceDto(1L, new byte[] {1});
        service.notifyResourceCreated(dto);
        verify(rabbitTemplate, times(1)).convertAndSend(any(), any(), eq(dto));
    }
}
