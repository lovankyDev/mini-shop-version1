package com.lovankydev.miniShopProject.controller.admin;

import com.lovankydev.miniShopProject.dto.request.RoleCreationRequest;
import com.lovankydev.miniShopProject.entity.Role;
import com.lovankydev.miniShopProject.service.PermissionService;
import com.lovankydev.miniShopProject.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/admin/role")
public class RoleController {

    RoleService roleService;

    @GetMapping
    public String roleMain(Model model){

        RoleCreationRequest role = new RoleCreationRequest();
        List<Role> roles = roleService.getAllRoles();
        List<String> permissions = roleService.getPermissionString();


        model.addAttribute("roles", roles);
        model.addAttribute("role", role);
        model.addAttribute("permissions", permissions);

        return "admin/role";
    }

    @PostMapping("/add-role")
    public String addRole(@ModelAttribute("role") RoleCreationRequest role){

        roleService.create(role);

        return "redirect:/admin/role";
    }

    @GetMapping("/delete")
    public String deleteRole(@RequestParam("name") String name){

        roleService.delete(name);

        return "redirect:/admin/role";
    }
}
