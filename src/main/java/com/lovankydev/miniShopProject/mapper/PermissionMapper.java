package com.lovankydev.miniShopProject.mapper;

import com.lovankydev.miniShopProject.dto.request.PermissionCreationRequest;
import com.lovankydev.miniShopProject.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    public Permission toPermission(PermissionCreationRequest permission);
}
