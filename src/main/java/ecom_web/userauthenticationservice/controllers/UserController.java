package ecom_web.userauthenticationservice.controllers;

import ecom_web.userauthenticationservice.dtos.LogInRequestDto;
import ecom_web.userauthenticationservice.dtos.SignUpRequestDto;
import ecom_web.userauthenticationservice.dtos.SignUpResponseDto;
import ecom_web.userauthenticationservice.dtos.TokenRequestDto;
import ecom_web.userauthenticationservice.exception.UserNotFoundException;
import ecom_web.userauthenticationservice.models.Token;
import ecom_web.userauthenticationservice.models.User;
import ecom_web.userauthenticationservice.services.UserService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;

@Getter
@Setter
@RestController
@RequestMapping("/users")
public class UserController {
    UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;

    }
    @PostMapping("/signup")
    public SignUpResponseDto SignUp(@RequestBody SignUpRequestDto requestDto) {
        System.out.println("Signup successful!");
        return userService.signup(requestDto.getName(),requestDto.getEmail(),requestDto.getPassword());
    }
    @PostMapping("/login")
    public Token Login(@RequestBody LogInRequestDto loginRequestDto) throws UserNotFoundException {

        return userService.login(loginRequestDto.getEmail(),loginRequestDto.getPassword());
    }
    @GetMapping("/sample")
    public String sample(){
        System.out.print("Recieved a call from product servcie ");
        return "";
    }
    @PostMapping("/logout")
    public void Logout(@RequestBody TokenRequestDto tokenRequestDto) {
        userService.logout(tokenRequestDto.getValue());
        return;
    }
    @GetMapping("/validate/{value}")
    public User validateToken(@PathVariable String value) {
        return userService.validateToken(value);
    }

}
