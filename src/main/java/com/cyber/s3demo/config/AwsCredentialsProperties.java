package com.cyber.s3demo.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@Component
@ConfigurationProperties(prefix = "aws.credentials")
public class AwsCredentialsProperties {

    @NotBlank
    private String accessKeyId;

    @NotBlank
    private String secretAccessKey;
}
