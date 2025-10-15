package com.lovankydev.miniShopProject.repository;

import com.lovankydev.miniShopProject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    public User findByUsername(String username);
}
