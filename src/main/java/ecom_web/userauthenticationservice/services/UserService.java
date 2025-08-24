package ecom_web.userauthenticationservice.services;

import ecom_web.userauthenticationservice.dtos.SignUpRequestDto;
import ecom_web.userauthenticationservice.dtos.SignUpResponseDto;
import ecom_web.userauthenticationservice.exception.UserNotFoundException;
import ecom_web.userauthenticationservice.models.Token;
import ecom_web.userauthenticationservice.models.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    public SignUpResponseDto signup(String name, String email, String password);
    public Token login(String email, String password) throws UserNotFoundException;
    public User validateToken(String value);
    public void logout(String value);
}
