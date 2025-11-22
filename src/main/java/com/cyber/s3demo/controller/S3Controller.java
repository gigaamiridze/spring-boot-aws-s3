package com.cyber.s3demo.controller;

import com.cyber.s3demo.model.S3ObjectDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RequestMapping("/s3")
public interface S3Controller {

    @PostMapping("/upload")
    ResponseEntity<Void> upload(@RequestParam("file") MultipartFile file) throws IOException;

    @GetMapping("/download/{fileName}")
    ResponseEntity<byte[]> download(@PathVariable String fileName);

    @DeleteMapping("/delete/{fileName}")
    ResponseEntity<Void> delete(@PathVariable String fileName);

    @GetMapping("/list")
    ResponseEntity<List<S3ObjectDTO>> listObjects();
}
