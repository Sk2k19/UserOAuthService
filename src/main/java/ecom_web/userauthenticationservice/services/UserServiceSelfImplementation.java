package ecom_web.userauthenticationservice.services;

import ecom_web.userauthenticationservice.config.ApplicationConfiguration;
import ecom_web.userauthenticationservice.dtos.SignUpRequestDto;
import ecom_web.userauthenticationservice.dtos.SignUpResponseDto;
import ecom_web.userauthenticationservice.dtos.TokenResponseDto;
import ecom_web.userauthenticationservice.exception.InvalidPasswordException;
import ecom_web.userauthenticationservice.exception.UserNotFoundException;
import ecom_web.userauthenticationservice.models.Token;
import ecom_web.userauthenticationservice.models.User;
import ecom_web.userauthenticationservice.repositories.TokenRepository;
import ecom_web.userauthenticationservice.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.*;

@Service
public class UserServiceSelfImplementation implements UserService {
    UserRepository userRepository;
    TokenRepository tokenRepository;
    BCryptPasswordEncoder bCryptPasswordEncoder;
    public UserServiceSelfImplementation(UserRepository userRepository,
                                         TokenRepository tokenRepository,
                                         BCryptPasswordEncoder bCryptPasswordEncoder
                                         ) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public SignUpResponseDto signup(SignUpRequestDto requestDto) {
        Optional<User> OptionalUser = userRepository.findByEmail(requestDto.getEmail());
        if(OptionalUser.isPresent()){
            // redirect to login page;
            return null;
        }else{
            User user = new User();
            user.setName(requestDto.getName());
            user.setEmail(requestDto.getEmail());
            user.setPassword(bCryptPasswordEncoder.encode(requestDto.getPassword()));
            user.setRoles(new ArrayList<>());
            userRepository.save(user);
            return user.responseDtofrom(user);// returning signupResponseDto from user .
        }

    }

    @Override
    public Token login(String email, String password) throws UserNotFoundException {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isEmpty()){
            throw new UserNotFoundException(email,"user with email:"+email+" not found");
        }else{
            User user = optionalUser.get();
            // generating a 128 bit ramdom string for tolen using java.security.SecureRandom;
            byte[] salt = new byte[16];
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextBytes(salt);
            String tokenValue = Base64.getEncoder().encodeToString(salt);

            if(bCryptPasswordEncoder.matches(password,user.getPassword())){
                Token token = new Token();
                token.setValue(tokenValue);
                token.setUser(user);
                return tokenRepository.save(token);

            }else{
                throw new InvalidPasswordException("invalid password");
            }
        }

    }

    @Override
    public User validateToken(String value) {
        Optional<Token> optionalToken = tokenRepository.findByValueAndIsDeletedFalseAndExpiresAtAfter(
                value,
                new Date());
        if(optionalToken.isPresent()){
            Token token = optionalToken.get();
            return token.getUser();
        }else{
            throw new RuntimeException("invvalid token value");
        }
    }

    @Override
    public void logout(String value) {
        Optional<Token> optionalToken = tokenRepository.findByValueAndIsDeletedFalseAndExpiresAtAfter(
                value,
                new Date());
        if(optionalToken.isPresent()){
            Token token = optionalToken.get();
            token.setIsDeleted(true);
            tokenRepository.save(token);
        }else{
            throw new RuntimeException("invvalid token");
        }
    }
}
