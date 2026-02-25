package com.epam.danylokubota.services.s3;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.io.WritableResource;
import org.springframework.stereotype.Service;

import com.epam.danylokubota.exceptions.AwsResourceException;
import com.epam.danylokubota.services.SavingService;

import io.awspring.cloud.s3.S3Template;

@Service
public class S3SavingService implements SavingService {

    private final S3Template s3Template;

    @Value("${aws.s3.bucket.name}")
    private String bucketName;

    public S3SavingService(S3Template s3Template) {
        this.s3Template = s3Template;
    }

    @Override
    public String saveFile(byte[] fileData, String resourceName) {

        var s3Resource = s3Template.upload(bucketName, resourceName, new ByteArrayInputStream(fileData));
        if (!s3Resource.exists()) {
            throw new AwsResourceException(String.format("Could not download file: {}", resourceName));
        }
        return resourceName;

    }

    @Override
    public byte[] getFile(String resourceName) {
        try {
            return s3Template.download(bucketName, resourceName).getContentAsByteArray();
        } catch (IOException e) {
            throw new AwsResourceException(String.format("Could not download file: {}", resourceName));
        }
    }

}
