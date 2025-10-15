package com.lovankydev.miniShopProject.service;

import com.lovankydev.miniShopProject.dto.request.RoleCreationRequest;
import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.entity.Role;

import java.util.List;

public interface RoleService {

    public void create(RoleCreationRequest role);

    public void delete(String name);

    public List<Role> getAllRoles();

    public Role getRoleByName(String name);

    public List<String> getPermissionString();
}
