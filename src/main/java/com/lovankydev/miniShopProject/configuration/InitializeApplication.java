package com.lovankydev.miniShopProject.configuration;

import com.lovankydev.miniShopProject.entity.Role;
import com.lovankydev.miniShopProject.entity.User;
import com.lovankydev.miniShopProject.enums.RoleName;
import com.lovankydev.miniShopProject.repository.RoleRepository;
import com.lovankydev.miniShopProject.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;


@Component
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class InitializeApplication implements CommandLineRunner {

    UserRepository userRepository;
    RoleRepository roleRepository;
    PasswordEncoder passwordEncoder;

    @Transactional
    public void createAdminIfNotExist(){
        User user = userRepository.findByUsername("admin");

        if(user == null){

            Role role = roleRepository.findById("ADMIN").orElseThrow(() -> {
                return new RuntimeException();
            });
            Set<Role> roles = new HashSet<>();
            roles.add(role);

            user = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("123"))
                    .roles(roles)
                    .build();


            userRepository.save(user);
        }

    }


    @Override
    public void run(String... args) throws Exception {
        createAdminIfNotExist();
    }
}
