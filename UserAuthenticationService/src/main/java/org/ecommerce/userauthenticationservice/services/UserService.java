package org.ecommerce.userauthenticationservice.services;

import org.ecommerce.userauthenticationservice.controllers.dtos.LoginRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.SignUpRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.TokenDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.UserDto;

public interface UserService {
    UserDto signUp(SignUpRequestDto requestDto);

    TokenDto login(LoginRequestDto requestDto);

    UserDto validate(String tokenValue);
}
