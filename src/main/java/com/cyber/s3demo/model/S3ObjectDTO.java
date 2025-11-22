package com.cyber.s3demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class S3ObjectDTO {

    private String key;

    private Long size;

    private Instant lastModified;

    private String storageClass;
}
