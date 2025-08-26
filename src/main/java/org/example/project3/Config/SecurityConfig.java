package org.example.project3.Config;

import lombok.RequiredArgsConstructor;
import org.example.project3.Service.MyUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final MyUserDetailsService myUserDetailsService;

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(myUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder());
        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity.csrf().disable()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .and()
                .authenticationProvider(daoAuthenticationProvider())
                .authorizeHttpRequests()
                .requestMatchers("/api/v1/customer/register", "/api/v1/employee/register").permitAll()
                .requestMatchers("/api/v1/customer/update", "/api/v1/customer/delete", "/api/v1/customer/accounts").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/create", "/api/v1/account/update/**", "/api/v1/account/delete/**", "/api/v1/account/withdraw", "/api/v1/account/transfer","/api/v1/account/deposit", "/api/v1/account/my-accounts").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/employee/update", "/api/v1/employee/delete").hasAuthority("EMPLOYEE")
                .requestMatchers("/api/v1/employee/get/**","/api/v1/customer/get/**").hasAnyAuthority("EMPLOYEE", "ADMIN")
                .requestMatchers("/api/v1/account/activate/**", "/api/v1/account/block/**", "/api/v1/account/details/**").hasAnyAuthority("EMPLOYEE", "ADMIN")
                .requestMatchers("/api/v1/customer/get-all", "/api/v1/employee/get-all", "/api/v1/account/get-all").hasAuthority("ADMIN")
                .anyRequest().authenticated()
                .and()
                .logout().logoutUrl("api/v1/auth/logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .and()
                .httpBasic();

        return httpSecurity.build();

    }
}
