package com.lovankydev.miniShopProject.service.impl;


import com.lovankydev.miniShopProject.dto.request.EmailUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.PasswordUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserAvatarUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.dto.response.UserResponse;
import com.lovankydev.miniShopProject.entity.Email;
import com.lovankydev.miniShopProject.entity.Image;
import com.lovankydev.miniShopProject.entity.Role;
import com.lovankydev.miniShopProject.entity.User;
import com.lovankydev.miniShopProject.enums.EmailStatus;
import com.lovankydev.miniShopProject.mapper.UserMapper;
import com.lovankydev.miniShopProject.repository.UserRepository;
import com.lovankydev.miniShopProject.service.CustomUserDetailService;
import com.lovankydev.miniShopProject.service.ImageService;
import com.lovankydev.miniShopProject.service.RoleService;
import com.lovankydev.miniShopProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {



    UserRepository userRepository;

    UserDetailsService userDetailsService;

    ImageService imageService;

    UserMapper userMapper;

    RoleService roleService;

    PasswordEncoder passwordEncoder;


    @Override
    public void register(UserCreationRequest userCreationRequest) {

        User user = userMapper.toUser(userCreationRequest);

        Image image = imageService.saveFileIntoStorage(userCreationRequest.getImage());

        Role role = roleService.getRoleByName("USER");

        String password = passwordEncoder.encode(userCreationRequest.getPassword());
        user.setPassword(password);

        User userUpdate = userRepository.save(user);


        Set<Email> emails = new HashSet<>();
        Email email = Email.builder()
                .email(userCreationRequest.getEmail())
                .status(EmailStatus.ACTIVE)
                .user(userUpdate)
                .build();
        emails.add(email);
        userUpdate.setEmails(emails);

        userUpdate.setImage(image);

        Set<Role> roles = new HashSet<>();
        roles.add(role);
        userUpdate.setRoles(roles);

        userRepository.save(userUpdate);
    }

    @Override
    public void delete(String id) {
        User user = userRepository.findById(id).orElseThrow(() ->{
            return new RuntimeException();
        });

        imageService.deleteFileInStorage(user.getImage());

        userRepository.delete(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        List<UserResponse> userResponses = new ArrayList<>();
        List<User> users = userRepository.findAll();
        users.stream().forEach(user -> {
            UserResponse userResponse = userMapper.toUserResponse(user);
            userResponses.add(userResponse);
        });

        return userResponses;
    }

    @Override
    public Set<String> getRoles(String username) {
        Set<String> roles = new HashSet<>();

        User user = userRepository.findByUsername(username);
        user.getRoles().stream().forEach(role -> {
            roles.add(role.getName());
        });

        return roles;
    }

    @Override
    public UserResponse getUserResponse(String username) {
        User user = userRepository.findByUsername(username);
        return userMapper.toUserResponse(user);
    }

    @Override
    public boolean updatePassword(PasswordUpdateRequest request) {
        if(!request.getConfirmPassword().equals(request.getNewPassword())) return false;

        User user = userRepository.findByUsername(request.getUsername());
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) return false;

        String password = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(password);

        userRepository.save(user);
        return true;
    }

    @Override
    public boolean updateAvatar(UserAvatarUpdateRequest request) {

        if(request.getFile().isEmpty()) return false;
        User user = userRepository.findByUsername(request.getUsername());

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) return false;
        Image image = imageService.saveFileIntoStorage(request.getFile());
        user.setImage(image);

        userRepository.save(user);

        return true;
    }

    @Override
    public boolean updateEmails(EmailUpdateRequest request) {

        if(request.getEmail().isEmpty()) return false;

        User user = userRepository.findByUsername(request.getUsername());

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))return false;

        Email email = Email.builder()
                .email(request.getEmail())
                .status(EmailStatus.ACTIVE)
                .user(user)
                .build();

        user.getEmails().add(email);
        userRepository.save(user);
        return true;
    }

}
