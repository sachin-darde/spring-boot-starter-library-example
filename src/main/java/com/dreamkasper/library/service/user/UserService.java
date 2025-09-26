package com.dreamkasper.library.service.user;

import com.dreamkasper.library.dto.http.user.UserLoginRequestDto;
import com.dreamkasper.library.dto.http.user.UserRegisterRequestDto;
import com.dreamkasper.library.entity.user.User;

public interface UserService {
    User createUser(UserRegisterRequestDto user);
    User login(UserLoginRequestDto loginDto);
    String generateToken(User user);
}
