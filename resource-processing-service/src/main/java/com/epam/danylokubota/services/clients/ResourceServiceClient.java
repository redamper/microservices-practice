package com.epam.danylokubota.services.clients;

import java.io.IOException;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(value = "resource-service", path = "/resources")
public interface ResourceServiceClient {

    @Retryable(includes = IOException.class, delay = 2000L, multiplier = 1.5)
    @GetMapping("/{id}")
    byte[] getResourceById(@PathVariable Long id);

}
