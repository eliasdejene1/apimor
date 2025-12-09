package com.ecc.apimor.mapper;


import com.ecc.apimor.dto.RimmCmpDTO;
import com.ecc.apimor.model.RimmCmp;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RimmCmpMapper {

    RimmCmpMapper INSTANCE = Mappers.getMapper(RimmCmpMapper.class);

    RimmCmpDTO toDTO(RimmCmp entity);
    RimmCmp toEntity(RimmCmpDTO dto);
}
