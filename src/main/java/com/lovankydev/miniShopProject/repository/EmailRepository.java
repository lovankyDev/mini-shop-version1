package com.lovankydev.miniShopProject.repository;

import com.lovankydev.miniShopProject.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailRepository extends JpaRepository<Email, String> {
}
