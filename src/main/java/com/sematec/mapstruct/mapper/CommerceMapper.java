package com.sematec.mapstruct.mapper;

import com.sematec.mapstruct.dto.CommerceDto;
import com.sematec.mapstruct.model.Commerce;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

// @Mapper(componentModel = "spring", imports = UUID.class)
@Mapper(componentModel = "spring")
public interface CommerceMapper {

    @Mapping(source = "commerce.promotionCode", target = "code")
        // @Mapping(target = "refId", expression = "java(UUID.randomUUID().toString())")
    CommerceDto modelToDto(Commerce commerce);

    List<CommerceDto> modelToDto(List<Commerce> commerce);

    @InheritInverseConfiguration
    Commerce dtoToModel(CommerceDto commerceDto);
}
