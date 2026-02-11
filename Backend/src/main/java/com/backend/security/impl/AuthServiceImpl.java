package com.backend.security.impl;

import com.backend.dto.UserDto;
import com.backend.security.AuthService;
import com.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    @Override
    public UserDto register(UserDto userDto) {
        return userService.createUser(userDto);
    }

    @Override
    public UserDto login(UserDto userDto) {
        return null;
    }
}
