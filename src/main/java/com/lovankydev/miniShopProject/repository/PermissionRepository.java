package com.lovankydev.miniShopProject.repository;

import com.lovankydev.miniShopProject.entity.Permission;
import jakarta.persistence.Persistence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, String> {
}
