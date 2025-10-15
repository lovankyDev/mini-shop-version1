package com.lovankydev.miniShopProject.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Data
public class Image {
    @Id
    @org.hibernate.annotations.UuidGenerator
    String id;
    String url;
}
