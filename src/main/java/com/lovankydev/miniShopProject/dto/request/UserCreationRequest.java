package com.lovankydev.miniShopProject.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class UserCreationRequest {


    String username;
    String password;
    String viewName;
    MultipartFile image;
    LocalDate dob;
    String email;

}
