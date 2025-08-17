package ecom_web.userauthenticationservice.security.services;

import ecom_web.userauthenticationservice.models.Role;
import org.springframework.security.core.GrantedAuthority;

public class CustomGrantAuthority implements GrantedAuthority {
    private Role role;
    public CustomGrantAuthority(Role role) {
        this.role = role;
    }
    @Override
    public String getAuthority() {
        return role.getName();
    }
}

