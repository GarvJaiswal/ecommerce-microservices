package org.ecommerce.userauthenticationservice.services;

import org.ecommerce.userauthenticationservice.exceptions.InvalidTokenException;
import org.ecommerce.userauthenticationservice.exceptions.PasswordMismatchException;
import org.ecommerce.userauthenticationservice.models.Token;
import org.ecommerce.userauthenticationservice.models.User;


public interface UserService {
    User signUp(String name, String email, String password);

    String login(String email, String password) throws PasswordMismatchException;

    User validateToken(String tokenValue) throws InvalidTokenException;
}