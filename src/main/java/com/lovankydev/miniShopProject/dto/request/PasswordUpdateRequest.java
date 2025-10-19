package com.lovankydev.miniShopProject.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class PasswordUpdateRequest {

    String username;
    String password;
    String newPassword;
    String confirmPassword;

}
