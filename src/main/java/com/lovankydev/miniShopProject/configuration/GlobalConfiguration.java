package com.lovankydev.miniShopProject.configuration;

import com.lovankydev.miniShopProject.entity.StaticLocation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GlobalConfiguration implements WebMvcConfigurer {

    @Value("${location.image.user}")
    private String userImgLocation;


    @Bean
    public StaticLocation staticLocation(){
        return new StaticLocation();
    }


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/userImg/**").addResourceLocations("file:"+userImgLocation);
    }
}
