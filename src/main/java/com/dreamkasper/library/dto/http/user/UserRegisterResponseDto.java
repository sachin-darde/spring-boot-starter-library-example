package com.dreamkasper.library.dto.http.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.dreamkasper.library.entity.user.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterResponseDto {
    private String message;
    private User user;
}
