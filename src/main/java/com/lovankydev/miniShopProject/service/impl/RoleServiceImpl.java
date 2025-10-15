package com.lovankydev.miniShopProject.service.impl;

import com.lovankydev.miniShopProject.dto.request.RoleCreationRequest;
import com.lovankydev.miniShopProject.entity.Permission;
import com.lovankydev.miniShopProject.entity.Role;
import com.lovankydev.miniShopProject.repository.RoleRepository;
import com.lovankydev.miniShopProject.service.PermissionService;
import com.lovankydev.miniShopProject.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {


    RoleRepository roleRepository;
    PermissionService permissionService;

    @Override
    public void create(RoleCreationRequest roleCreationRequest) {
        Set<Permission> permissions = new HashSet<>();

        roleCreationRequest.getPermissions().stream().forEach(pmsName -> {
            Permission permission = permissionService.getPermissionByName(pmsName);
            permissions.add(permission);
        });
        Role role = Role.builder()
                .name(roleCreationRequest.getName())
                .permissions(permissions)
                .build();
        roleRepository.save(role);
    }

    @Override
    public void delete(String name) {
        Role role = getRoleByName(name);
        roleRepository.delete(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role getRoleByName(String name) {
        return roleRepository.findById(name).orElseThrow(() -> {
            return new RuntimeException();
        });
    }

    @Override
    public List<String> getPermissionString() {
        return permissionService.getPermissionString();
    }
}
