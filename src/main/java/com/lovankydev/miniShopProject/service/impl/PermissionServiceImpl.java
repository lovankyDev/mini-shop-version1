package com.lovankydev.miniShopProject.service.impl;

import com.lovankydev.miniShopProject.dto.request.PermissionCreationRequest;
import com.lovankydev.miniShopProject.entity.Permission;
import com.lovankydev.miniShopProject.mapper.PermissionMapper;
import com.lovankydev.miniShopProject.repository.PermissionRepository;
import com.lovankydev.miniShopProject.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    @Override
    public List<String> getPermissionString() {

        List<String> permissionString = new ArrayList<>();
        List<Permission> permissions = permissionRepository.findAll();
        permissions.stream().forEach(p -> {
            permissionString.add(p.getName());
        });

        return permissionString;
    }

    @Override
    public List<Permission> getAllPermission() {
        return permissionRepository.findAll();
    }

    @Override
    public void create(PermissionCreationRequest permission) {
        permissionRepository.save(permissionMapper.toPermission(permission));
    }

    @Override
    public void delete(String name) {
        Permission permission = getPermissionByName(name);
        permissionRepository.delete(permission);
    }

    @Override
    public Permission getPermissionByName(String name) {
        return permissionRepository.findById(name).orElseThrow(() -> {
            return new RuntimeException();
        });
    }

}
