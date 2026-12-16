package org.ecommerce.userauthenticationservice.controllers;

import org.ecommerce.userauthenticationservice.controllers.dtos.LoginRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.SignUpRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.TokenDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.UserDto;
import org.ecommerce.userauthenticationservice.models.User;
import org.ecommerce.userauthenticationservice.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto requestDto) {
        User user = userService.signUp(
                requestDto.getName(),
                requestDto.getEmail(),
                requestDto.getPassword()
        );

        return UserDto.from(user);
    }

    @PostMapping("/login")
    public TokenDto login(@RequestBody LoginRequestDto requestDto) {
        return null;
    }

    @GetMapping("/validate/{tokenValue}")
    public UserDto validateToken(@PathVariable("tokenValue") String tokenValue) {
        return null;
    }

    //TODO
//    public logOut() {
//
//    }
}