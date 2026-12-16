package org.ecommerce.userauthenticationservice.services;

import org.ecommerce.userauthenticationservice.models.Token;
import org.ecommerce.userauthenticationservice.models.User;


public interface UserService {
    User signUp(String name, String email, String password);

    Token login(String email, String password);

    User validateToken(String tokenValue);
}