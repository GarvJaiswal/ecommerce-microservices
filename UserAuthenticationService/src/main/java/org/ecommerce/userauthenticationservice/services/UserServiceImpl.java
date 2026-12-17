package org.ecommerce.userauthenticationservice.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import org.apache.commons.lang3.RandomStringUtils;
import org.ecommerce.userauthenticationservice.exceptions.InvalidTokenException;
import org.ecommerce.userauthenticationservice.exceptions.PasswordMismatchException;
import org.ecommerce.userauthenticationservice.models.Token;
import org.ecommerce.userauthenticationservice.models.User;
import org.ecommerce.userauthenticationservice.repositories.TokenRepository;
import org.ecommerce.userauthenticationservice.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private TokenRepository tokenRepository;
    private SecretKey secretKey;

    public UserServiceImpl(UserRepository userRepository,
                           BCryptPasswordEncoder bCryptPasswordEncoder,
                           TokenRepository tokenRepository,
                           SecretKey secretKey) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepository = tokenRepository;
        this.secretKey = secretKey;
    }


    @Override
    public User signUp(String name, String email, String password) {
        //Check if there's already a user with the email or not.
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isPresent()) {
            //redirect to the login page.
            return optionalUser.get();
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        // User BCryptPasswordEncoder to encode the password.
        user.setPassword(bCryptPasswordEncoder.encode(password));

        return userRepository.save(user);
    }

//    @Override
//    public Token login(String email, String password) throws PasswordMismatchException {
//        Optional<User> optionalUser = userRepository.findByEmail(email);
//
//        if (optionalUser.isEmpty()) {
//            //redirect the user to the signUp page.
//            return null;
//        }
//
//        User user = optionalUser.get();
//
//        if(!bCryptPasswordEncoder.matches(password, user.getPassword())) {
//            //Login unsuccessful.
//            throw new PasswordMismatchException("Incorrect password.");
//        }
//
//        //Login successful.
//        //Generate the Token.
//        Token token = new Token();
//        token.setUser(user);
//
//        /// random alphanumeric string of 128 characters.
//        token.setTokenValue(RandomStringUtils.randomAlphanumeric(128));
//
//        Calendar calendar = Calendar.getInstance();
//        calendar.add(Calendar.DAY_OF_YEAR, 30);
//        Date expiryDate = calendar.getTime();
//        token.setExpiryAt(expiryDate);
//
//        return tokenRepository.save(token);
//    }
/*This was to test
* validation using a random string*/
//    @Override
//    public User validateToken(String tokenValue) throws InvalidTokenException {
//        Optional<Token> optionalToken = tokenRepository.findByTokenValueAndExpiryAtGreaterThan(
//                tokenValue,
//                new Date());
//
//        if (optionalToken.isEmpty()) {
//            //Invalid token
//            throw new InvalidTokenException("Invalid token.");
//        }
//
//        //Token is valid.
//        Token token = optionalToken.get();
//        return token.getUser();
//    }

    @Override
    public String login(String email, String password) throws PasswordMismatchException {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            //redirect the user to the signUp page.
            return null;
        }

        User user = optionalUser.get();

        if(!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            //Login unsuccessful.
            throw new PasswordMismatchException("Incorrect password.");
        }
    //Generate a JWT Token using JJWT library.

    //Let's not hardcode the payload, instead create a payload from the user details.
//        String payload = "{\n" +
//                "  \"email\": \"shubham@gmail.com\",\n" +
//                "  \"userId\": \"2\",\n" +
//                "  \"roles\": [\"STUDENT\"],\n" +
//                "  \"expiry\": \"2025-10-05T12:34:56Z\"\n" +
//                "}";

    Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "scaler.com");
        claims.put("userId", user.getId());

    Calendar calendar = Calendar.getInstance();
    calendar.add(Calendar.DAY_OF_YEAR, 30);
    Date expiryDate = calendar.getTime();

    claims.put("exp", expiryDate);
    claims.put("roles", user.getRoles());

//        MacAlgorithm macAlgorithm = Jwts.SIG.HS256;
//        SecretKey secretKey = macAlgorithm.key().build();

//        byte[] payloadBytes = payload.getBytes(StandardCharsets.UTF_8);
//        String token = Jwts.builder().content(payloadBytes).compact();

    String jwtToken = Jwts.builder().claims(claims).signWith(secretKey).compact();

    //Create a UserSession as well here in order to store more details with the token.
        return jwtToken;
}

    @Override
    public User validateToken(String tokenValue) throws InvalidTokenException {
//        Optional<Token> optionalToken = tokenRepository.findByTokenValueAndExpiryAtGreaterThan(
//                tokenValue,
//                new Date());
//
//        if (optionalToken.isEmpty()) {
//            //Invalid token
//            throw new InvalidTokenException("Invalid token.");
//        }
//
//        //Token is valid.
//        Token token = optionalToken.get();
//        return token.getUser();

        JwtParser jwtParser = Jwts.parser().verifyWith(secretKey).build();
        Claims claims = jwtParser.parseSignedClaims(tokenValue).getPayload();

        System.out.println(claims);

//        Date expiryDate = (Date) claims.get("exp");
//        Date currentDate = new Date();

        Long expiryTime = (Long) claims.get("exp");
        Long currentTime = System.currentTimeMillis();

        if (expiryTime < currentTime) {
            //Token is InValid.


            //TODO - Check expiry Time and current time (Milliseconds vs Seconds) issue.
            System.out.println("Expiry time : " + expiryTime);
            System.out.println("Current time : " + currentTime);

            throw new InvalidTokenException("Invalid JWT token.");
        }

        //Token is Valid.
        Long userId = (Long) claims.get("userId");
        Optional<User> optionalUser = userRepository.findById(userId);

        return optionalUser.get();
    }
}


/// Secret Key - in the vault / AWS secret manager
