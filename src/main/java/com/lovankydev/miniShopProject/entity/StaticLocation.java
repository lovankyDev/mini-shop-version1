package com.lovankydev.miniShopProject.entity;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StaticLocation {

    @Value("${location.image.user}")
    private String userImgLocation;

    @Value("${location.image.default}")
    private String userDefaultLocation;
}
