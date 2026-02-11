package com.codewithmosh.springapistarter.mappers;

import com.codewithmosh.springapistarter.dtos.UserDto;
import com.codewithmosh.springapistarter.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface Usermapper {
    @Mapping(target = "createdAt",expression = "java(java.time.LocalDateTime.now())")
    UserDto toDto(User user);
}
