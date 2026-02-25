package com.epam.danylokubota.services;

public interface SavingService {
    String saveFile(byte[] fileData, String name);
    byte[] getFile(String name);
}
