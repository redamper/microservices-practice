package com.epam.danylokubota.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResourceDto {
    private Long id;
    private String resourceName;
    private byte[] songData;
}
