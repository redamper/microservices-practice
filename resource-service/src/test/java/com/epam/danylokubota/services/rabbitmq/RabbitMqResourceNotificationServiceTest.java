package com.epam.danylokubota.services.rabbitmq;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import com.epam.danylokubota.dtos.ResourceDto;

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
        var dto = new ResourceDto(1L, "resource-name", new byte[] {1});
        service.notifyResourceCreated(dto);
        verify(rabbitTemplate, times(1)).convertAndSend(any(), any(), eq(dto));
    }
}
