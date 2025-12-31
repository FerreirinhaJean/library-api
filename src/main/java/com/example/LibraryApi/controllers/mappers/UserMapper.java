package com.example.LibraryApi.controllers.mappers;

import com.example.LibraryApi.controllers.dtos.UserCreationRequestDTO;
import com.example.LibraryApi.models.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserCreationRequestDTO userCreationRequestDTO);

}
