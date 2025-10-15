package com.lovankydev.miniShopProject.controller;

import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller("clientUserController")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserController {


    UserService userService;

    @GetMapping("/register")
    public String registration(Model model){

        UserCreationRequest user = new UserCreationRequest();
        model.addAttribute("user", user);

        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user")UserCreationRequest userCreationRequest){

        userService.register(userCreationRequest);

        return "redirect:/register";
    }

    @GetMapping("/login")
    public String login(){

        return "login";
    }

}
