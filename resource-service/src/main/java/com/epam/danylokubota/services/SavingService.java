package com.epam.danylokubota.services;

public interface SavingService {
    String saveFile(byte[] fileData, String name);
    String saveFile(byte[] fileData, String bucketName, String name);
    void removeFile(String bucketName, String name);
    byte[] getFile(String name);
    byte[] getFile(String name, String bucketName);
}
