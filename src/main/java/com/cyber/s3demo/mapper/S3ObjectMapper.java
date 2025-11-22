package com.cyber.s3demo.mapper;

import com.cyber.s3demo.model.S3ObjectDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface S3ObjectMapper {

    @Mapping(target = "key", expression = "java(source.key())")
    @Mapping(target = "size", expression = "java(source.size())")
    @Mapping(target = "lastModified", expression = "java(source.lastModified())")
    @Mapping(target = "storageClass", expression = "java(source.storageClassAsString())")
    S3ObjectDTO toDto(S3Object source);

    List<S3ObjectDTO> toDtoList(List<S3Object> sources);
}
