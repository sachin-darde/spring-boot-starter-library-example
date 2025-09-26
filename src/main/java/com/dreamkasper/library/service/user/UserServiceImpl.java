package com.dreamkasper.library.service.user;

import java.util.Map;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dreamkasper.library.dto.http.user.UserLoginRequestDto;
import com.dreamkasper.library.dto.http.user.UserRegisterRequestDto;
import com.dreamkasper.library.entity.user.User;
import com.dreamkasper.library.entity.user.UserRoleEnum;
import com.dreamkasper.library.repository.UserRepository;
import com.dreamkasper.library.util.JwtUtil;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Override
    public User createUser(UserRegisterRequestDto userDto) {
        // Check if user already exists first
        Optional<User> existingUser = userRepository.findByEmail(userDto.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        // Create new user
        String encryptedPassword = passwordEncoder.encode(userDto.getPassword());
        User user = User.builder()
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .email(userDto.getEmail())
                .encryptedPassword(encryptedPassword)
                .phone(userDto.getPhone())
                .role(UserRoleEnum.USER)
                .build();

        User savedUser = userRepository.save(user);
        return savedUser;
    }

    @Override
    public User login(UserLoginRequestDto loginDto) {
        Optional<User> user = userRepository.findByEmail(loginDto.getEmail());
        if (user.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        if (!passwordEncoder.matches(loginDto.getPassword(), user.get().getEncryptedPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return user.get();
    }

    @Override
    public String generateToken(User user) {
        System.out.println("user: " + user);
        return jwtUtil.generateToken(user.getEmail(), Map.of("role", user.getRole(), "userId", user.getId(), "name",
                user.getFirstName() + " " + user.getLastName()));
    }
}
