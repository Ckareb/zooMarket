package com.material.resources.auth.model.mapper;

import com.material.resources.auth.model.dto.UsersDto;
import com.material.resources.auth.model.entity.UsersEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    UsersEntity toEntity(UsersDto usersDto);
}
