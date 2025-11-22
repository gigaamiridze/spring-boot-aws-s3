package com.cyber.s3demo.controller;

import com.cyber.s3demo.mapper.S3ObjectMapper;
import com.cyber.s3demo.model.S3ObjectDTO;
import com.cyber.s3demo.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.io.IOException;
import java.util.List;

@RestController
public class S3ControllerBean implements S3Controller {

    @Autowired
    private S3Service s3Service;

    @Autowired
    private S3ObjectMapper s3ObjectMapper;

    @Override
    public ResponseEntity<Void> upload(MultipartFile file) throws IOException {
        s3Service.upload(file.getOriginalFilename(), file.getBytes());
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<byte[]> download(String fileName) {
        byte[] fileContent = s3Service.download(fileName);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileContent);
    }

    @Override
    public ResponseEntity<Void> delete(String fileName) {
        s3Service.delete(fileName);
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<List<S3ObjectDTO>> listObjects() {
        List<S3Object> listObjects = s3Service.listObjects();
        List<S3ObjectDTO> response = s3ObjectMapper.toDtoList(listObjects);
        return ResponseEntity.ok(response);
    }
}
