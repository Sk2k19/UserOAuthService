package ecom_web.userauthenticationservice.models;

import ecom_web.userauthenticationservice.dtos.SignUpRequestDto;
import ecom_web.userauthenticationservice.dtos.SignUpResponseDto;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@Entity(name = "users")
public class User extends BaseModel {

    private String name;
    private String email;
    private String password;
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Role> roles;
    public  SignUpResponseDto responseDtofrom(User user) {
        SignUpResponseDto resquestDto = new SignUpResponseDto();
        resquestDto.setName(user.getName());
        resquestDto.setEmail(user.getEmail());

        for(Role role:user.getRoles()){
            resquestDto.getRoles().add(role.getName());
        }
       return resquestDto;
    }
}
