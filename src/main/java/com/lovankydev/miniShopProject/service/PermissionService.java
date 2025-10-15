package com.lovankydev.miniShopProject.service;

import com.lovankydev.miniShopProject.dto.request.PermissionCreationRequest;
import com.lovankydev.miniShopProject.entity.Permission;

import java.util.List;

public interface PermissionService {

    public List<String> getPermissionString();

    public List<Permission> getAllPermission();

    public void create(PermissionCreationRequest permission);

    public void delete(String name);

    public Permission getPermissionByName(String name);
}
