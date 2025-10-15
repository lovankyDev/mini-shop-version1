package com.lovankydev.miniShopProject.entity;

import com.lovankydev.miniShopProject.enums.EmailStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@Builder
public class Email {
    @Id
    String email;
    @Enumerated(EnumType.STRING)
    EmailStatus status;

    @ManyToOne
    @JoinColumn( name = "user_id")
    User user;
}
