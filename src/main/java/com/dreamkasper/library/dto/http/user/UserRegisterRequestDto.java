package com.dreamkasper.library.dto.http.user;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;
import lombok.Getter;

@Data
public class UserRegisterRequestDto {
    @NotBlank(message = "First name cannot be blank")
    private String firstName;
    
    @NotBlank(message = "Last name cannot be blank")
    private String lastName;
    
    @NotBlank(message = "Email cannot be blank")
    private String email;
    
    @NotBlank(message = "Password cannot be blank")
    private String password;
    private String phone;
}
