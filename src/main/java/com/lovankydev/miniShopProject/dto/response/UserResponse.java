package com.lovankydev.miniShopProject.dto.response;

import com.lovankydev.miniShopProject.entity.Email;
import com.lovankydev.miniShopProject.entity.Image;
import com.lovankydev.miniShopProject.entity.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;


@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class UserResponse {


    String id;
    String viewName;
    Image image;
    Set<Role> roles;
    LocalDate dob;
    Set<Email> emails;

}
