package com.dreamkasper.library.dto.http.user;

import com.dreamkasper.library.entity.user.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginResponseDto {
    private String message;
    private String token;
    private User user;
}
