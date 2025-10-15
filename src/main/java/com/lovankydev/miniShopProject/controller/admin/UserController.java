package com.lovankydev.miniShopProject.controller.admin;

import com.lovankydev.miniShopProject.dto.response.UserResponse;
import com.lovankydev.miniShopProject.entity.StaticLocation;
import com.lovankydev.miniShopProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller("adminUserController")
@RequestMapping("/admin")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserController {

    UserService userService;

    @GetMapping
    public String homePage() {
        return "admin/index";
    }

    @GetMapping("/users")
    public String userManagement(Model model) {
        List<UserResponse> users = userService.getAllUsers();
        users.stream().forEach(user -> {
            user.getEmails().stream().forEach(email -> {
                System.out.println(email.getEmail());
            });
        });

        model.addAttribute("users", users);

        return "admin/userManagement";
    }
    @GetMapping("/delete")
    public String deleteUser(@RequestParam("id") String id){
        userService.delete(id);
        return "redirect:/admin/users";
    }
}
