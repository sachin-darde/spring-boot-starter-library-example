package com.dreamkasper.library.entity.user;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, name = "first_name")
    private String firstName;
    @Column(nullable = false, name = "last_name")
    private String lastName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "role", columnDefinition = "varchar(255) default 'USER'")
    private UserRoleEnum role;
    @Column(nullable = false, name = "email", unique = true)
    private String email;
    @Column(nullable = false, name = "encrypted_password")
    @JsonIgnore
    private String encryptedPassword;
    @Column(nullable = true, name = "phone")
    private String phone;
    @Column(nullable = false, name = "created_at")
    @CreationTimestamp
    private String createdAt;
    @Column(nullable = false, name = "updated_at")
    @UpdateTimestamp
    private String updatedAt;
}
