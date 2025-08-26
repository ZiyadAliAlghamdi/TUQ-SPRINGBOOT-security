package org.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "username cannot be empty")
    @Column(nullable = false,unique = true)
    @Size(min = 4, max = 10, message = "username length must be between 4 and 10 characters")
    private String username;

    @NotEmpty(message = "password cannot be empty")
    @Column(nullable = false)
    @Size(min = 6,message = "password length must be at least 6 characters")
    private String password;

    @NotEmpty(message = "name cannot be empty")
    @Column(nullable = false)
    @Size(min = 2, max = 20, message = "name length must be between 2 and 20 characters. ")
    private String name;

    @NotEmpty(message = "email cannot be empty")
    @Email(message = "email must be valid")
    @Column(nullable = false,unique = true)
    private String email;

    @NotEmpty(message = "role cannot be empty")
    @Pattern(regexp = "^(CUSTOMER|EMPLOYEE|ADMIN)$",
            message = "Role must be CUSTOMER, EMPLOYEE or ADMIN")
    private String role;

    @OneToOne(cascade = CascadeType.ALL,mappedBy = "user")
    @JsonIgnore
    private Employee employee;


    @OneToOne(cascade = CascadeType.ALL,mappedBy = "user")
    @JsonIgnore
    private Customer customer;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(role));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
