package com.backend.security;

import com.backend.dto.UserDto;

public interface AuthService {
    UserDto register(UserDto userDto);
    UserDto login(UserDto userDto);
}
