package com.epam.danylokubota;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@EnableResilientMethods
public class ResourceProcessingService {

	public static void main(String[] args) {
		SpringApplication.run(ResourceProcessingService.class, args);
	}

}
