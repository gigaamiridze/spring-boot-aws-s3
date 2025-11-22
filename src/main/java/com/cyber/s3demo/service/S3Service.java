package com.cyber.s3demo.service;

import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.List;

public interface S3Service {

    void upload(String key, byte[] content);

    byte[] download(String key);

    void delete(String key);

    List<S3Object> listObjects();
}
