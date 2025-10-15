package com.lovankydev.miniShopProject.mapper;

import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.dto.response.UserResponse;
import com.lovankydev.miniShopProject.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "image", ignore = true)
    @Mapping(target = "emails", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "password", ignore = true)
    public User toUser(UserCreationRequest userCreationRequest);

    public UserResponse toUserResponse(User user);
}
