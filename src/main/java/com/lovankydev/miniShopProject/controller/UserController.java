package com.lovankydev.miniShopProject.controller;

import com.lovankydev.miniShopProject.dto.request.EmailUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.PasswordUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserAvatarUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.dto.response.UserResponse;
import com.lovankydev.miniShopProject.entity.Email;
import com.lovankydev.miniShopProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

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

    @GetMapping("/individual")
    public String accountManagement(Model model){

        String username = getUsername() ;

        UserResponse userResponse = userService.getUserResponse(username);

        model.addAttribute("user", userResponse);
        model.addAttribute("username", username);

        return "accountManagement";
    }

    @GetMapping("/update-password")
    public String updatePassword(Model model){

        String username = getUsername() ;
        PasswordUpdateRequest request = new PasswordUpdateRequest();
        request.setUsername(username);
        model.addAttribute("request", request);
        return "changePassword";
    }

    @PostMapping("/update-password")
    public String updatePassword(@ModelAttribute("request") PasswordUpdateRequest request){

       return userService.updatePassword(request)
               ? "redirect:./"
               : "redirect:/update-password?username=" + request.getUsername();
    }

    @GetMapping("/update-avatar")
    public String updateAvatar(Model model){
        String username = getUsername() ;
        UserAvatarUpdateRequest request = new UserAvatarUpdateRequest();
        request.setUsername(username);
        model.addAttribute("request", request);

        return "changeAvatar";
    }

    @PostMapping("/update-avatar")
    public String updateAvatar(@ModelAttribute("request") UserAvatarUpdateRequest request){
        return userService.updateAvatar(request)
                ? "redirect:./"
                : "redirect:/update-avatar?username=" + request.getUsername();
    }

    @GetMapping("/update-email")
    public String updateEmail(Model model){
        String username = getUsername();
        EmailUpdateRequest request = new EmailUpdateRequest();
        request.setUsername(username);

        UserResponse user = userService.getUserResponse(username);
        Set<Email> emails = user.getEmails();

        model.addAttribute("request", request);
        model.addAttribute("emails", emails);

        return "updateEmail";
    }

    @PostMapping("/update-email")
    public String updateEmail(@ModelAttribute("request") EmailUpdateRequest request){
        return "redirect";
    }


    private String getUsername(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}
