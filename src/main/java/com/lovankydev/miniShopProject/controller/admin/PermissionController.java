package com.lovankydev.miniShopProject.controller.admin;

import com.lovankydev.miniShopProject.dto.request.PermissionCreationRequest;
import com.lovankydev.miniShopProject.entity.Permission;
import com.lovankydev.miniShopProject.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {

    PermissionService permissionService;

    @GetMapping("/permission")
    public String addPermission( Model model){

        PermissionCreationRequest permission = new PermissionCreationRequest();
        List<Permission> permissions = permissionService.getAllPermission();

        model.addAttribute("permission", permission);
        model.addAttribute("permissions", permissions);

        return "admin/permission";
    }
    @PostMapping("/add-permission")
    public String addPermission(@ModelAttribute("permission")PermissionCreationRequest permission){

        permissionService.create(permission);

        return "redirect:/admin/permission";
    }

    @GetMapping("/permission/delete")
    public String deletePermission(@RequestParam("name") String name){

        permissionService.delete(name);

        return "redirect:../permission";
    }




}
