package com.material.resources.crudMaterial.model.mapper;

import com.material.resources.crudMaterial.model.dto.MaterialResourcesDto;
import com.material.resources.crudMaterial.model.dto.RequestForMaterialResourcesDto;
import com.material.resources.crudMaterial.model.entity.MaterialResourcesEntity;
import com.material.resources.crudMaterial.model.entity.RequestForMaterialResourcesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaterialResourcesMapper {
    MaterialResourcesMapper INSTANCE = Mappers.getMapper(MaterialResourcesMapper.class);
    MaterialResourcesEntity toEntity(MaterialResourcesDto dto);
    MaterialResourcesDto fromEntity(MaterialResourcesEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "id", target = "materialResourcesId")
    RequestForMaterialResourcesDto toDto(MaterialResourcesDto dto);

    RequestForMaterialResourcesEntity toEntity(RequestForMaterialResourcesDto dto);
    RequestForMaterialResourcesDto fromEntity(RequestForMaterialResourcesEntity entity);
}
