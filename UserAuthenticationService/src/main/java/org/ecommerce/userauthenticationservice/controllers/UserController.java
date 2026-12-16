package org.ecommerce.userauthenticationservice.controllers;

import org.ecommerce.userauthenticationservice.controllers.dtos.LoginRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.SignUpRequestDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.TokenDto;
import org.ecommerce.userauthenticationservice.controllers.dtos.UserDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto requestDto){
        return null;
    }

    @PostMapping("/login")
    public TokenDto login(@RequestBody LoginRequestDto requestDto){
        return null;
    }

    @GetMapping("/validate/{tokenValue}")
    public UserDto validate(@PathVariable("tokenValue") String tokenValue){
        return null;
    }


//    public UserDto logout(){
//        return null;
//    }
}
