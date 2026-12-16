package org.ecommerce.userauthenticationservice.services;

import org.ecommerce.userauthenticationservice.controllers.dtos.LoginRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.SignUpRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.TokenDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.UserDto;

public class UserServiceImpl implements UserService {
    @Override
    public UserDto signUp(SignUpRequestDto requestDto) {
        return null;
    }

    @Override
    public TokenDto login(LoginRequestDto requestDto) {
        return null;
    }

    @Override
    public UserDto validate(String tokenValue) {
        return null;
    }
}
