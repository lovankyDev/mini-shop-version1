package com.lovankydev.miniShopProject.controller;

import com.lovankydev.miniShopProject.enums.RoleName;
import com.lovankydev.miniShopProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class HomeController {


    UserService userService;


    @GetMapping
    public String pageWelcome() {
        return "welcome";
    }

    @GetMapping("/home")
    public String home(Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Set<String> roles = userService.getRoles(username);
        if(roles.contains(RoleName.ADMIN.name())){
            return "admin/home";
        }
        model.addAttribute("username", username);

        return "home";
    }
}
