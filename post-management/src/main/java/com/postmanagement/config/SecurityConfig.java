package com.postmanagement.config;

import com.postmanagement.service.CustomUserDetailService;
import com.postmanagement.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.session.security.web.authentication.SpringSessionRememberMeServices;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UserService userService){
        return new CustomUserDetailService(userService);
    }

    @Bean
    DaoAuthenticationProvider daoAuthenticationProvider(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder){
       DaoAuthenticationProvider dao = new DaoAuthenticationProvider(userDetailsService);
       dao.setPasswordEncoder(passwordEncoder);
       return dao;
    }

    @Bean
    public SpringSessionRememberMeServices rememberMeServices(){
        SpringSessionRememberMeServices rememberMeServices = new SpringSessionRememberMeServices();
        rememberMeServices.setAlwaysRemember(true);
        rememberMeServices.setValiditySeconds(30 * 24 * 60 * 60);
        return rememberMeServices;
    }

   @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
       http.authorizeHttpRequests((requests) -> ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)requests
               .requestMatchers("/","/login","/register").permitAll()
               .requestMatchers("/users/**","/tags/**","/posts/**").hasRole("ADMIN")
               .anyRequest()).authenticated());
       http.formLogin(form -> form.loginPage("/login")
               .defaultSuccessUrl("/")
               .failureUrl("/login?error")
               .permitAll()
       );
       http.exceptionHandling(e -> e.accessDeniedPage("/deny-access"));
       http.sessionManagement(s -> s.maximumSessions(1)
               .maxSessionsPreventsLogin(false)
               .expiredUrl("/login?expered")
       );
       http.rememberMe(r -> r.rememberMeServices(rememberMeServices()));

       return (SecurityFilterChain)http.build();

    }


}
