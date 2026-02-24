package com.epam.danylokubota.services;

import com.epam.danylokubota.dtos.ResourceDto;

public interface ResourceNotificationService {
    void notifyResourceCreated(ResourceDto resourceDto);
}
