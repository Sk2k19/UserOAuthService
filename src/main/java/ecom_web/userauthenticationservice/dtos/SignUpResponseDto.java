package ecom_web.userauthenticationservice.dtos;

import ecom_web.userauthenticationservice.models.Role;
import lombok.Getter;
import lombok.Setter;


import java.util.List;

@Getter
@Setter

public class SignUpResponseDto {
    private String name;
    private String email;
    private List<String> roles;
}
