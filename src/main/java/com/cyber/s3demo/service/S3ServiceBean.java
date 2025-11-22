package com.cyber.s3demo.service;

import com.cyber.s3demo.config.AwsS3Properties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.List;

@Service
public class S3ServiceBean implements S3Service {

    @Autowired
    private S3Client s3Client;

    @Autowired
    private AwsS3Properties awsS3Properties;

    @Override
    public void upload(String key, byte[] content) {
        PutObjectRequest putRequest = PutObjectRequest.builder()
                .bucket(awsS3Properties.getBucketName())
                .key(key)
                .build();

        s3Client.putObject(putRequest, RequestBody.fromBytes(content));
    }

    @Override
    public byte[] download(String key) {
        GetObjectRequest getRequest = GetObjectRequest.builder()
                .bucket(awsS3Properties.getBucketName())
                .key(key)
                .build();

        return s3Client.getObjectAsBytes(getRequest).asByteArray();
    }

    @Override
    public void delete(String key) {
        DeleteObjectRequest deleteRequest = DeleteObjectRequest.builder()
                .bucket(awsS3Properties.getBucketName())
                .key(key)
                .build();

        s3Client.deleteObject(deleteRequest);
    }

    @Override
    public List<S3Object> listObjects() {
        ListObjectsV2Request request = ListObjectsV2Request.builder()
                .bucket(awsS3Properties.getBucketName())
                .build();

        return s3Client.listObjectsV2(request).contents();
    }
}
