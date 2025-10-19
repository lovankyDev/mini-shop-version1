package com.lovankydev.miniShopProject.service;

import com.lovankydev.miniShopProject.dto.request.EmailUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.PasswordUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserAvatarUpdateRequest;
import com.lovankydev.miniShopProject.dto.request.UserCreationRequest;
import com.lovankydev.miniShopProject.dto.response.UserResponse;
import com.lovankydev.miniShopProject.entity.User;

import java.util.List;
import java.util.Set;

public interface UserService {

    public void register( UserCreationRequest userCreationRequest);

    public void delete(String id);

    public List<UserResponse> getAllUsers();

    public Set<String> getRoles(String username);

    public UserResponse getUserResponse(String username);

    public boolean updatePassword(PasswordUpdateRequest request);

    public boolean updateAvatar(UserAvatarUpdateRequest request);

    public boolean updateEmails(EmailUpdateRequest request);
}
