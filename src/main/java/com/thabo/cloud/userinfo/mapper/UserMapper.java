package com.thabo.cloud.userinfo.mapper;

import com.thabo.cloud.userinfo.DTO.UserDTO;
import com.thabo.cloud.userinfo.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User mapUserDTOToUser(UserDTO userDTO);
    UserDTO mapUserToUserDTO(User user);
}
