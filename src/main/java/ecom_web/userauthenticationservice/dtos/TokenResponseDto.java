package ecom_web.userauthenticationservice.dtos;

import ecom_web.userauthenticationservice.models.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class TokenResponseDto {
    private String value;
    private User user;

}
