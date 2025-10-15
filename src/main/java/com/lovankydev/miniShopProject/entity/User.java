package com.lovankydev.miniShopProject.entity;

import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.web.servlet.FilterRegistration;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Data
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@EqualsAndHashCode(exclude = {"image", "roles", "emails"})
public class User {

    @Id
    @org.hibernate.annotations.UuidGenerator
    String id;
    String username;
    String password;
    @Column(columnDefinition = "NVARCHAR(255)")
    String viewName;
    @OneToOne(cascade = CascadeType.ALL)
    Image image;
    LocalDate dob;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    Set<Email> emails;

    @NotNull
    @ManyToMany(fetch = FetchType.EAGER)
    Set<Role> roles;
}
