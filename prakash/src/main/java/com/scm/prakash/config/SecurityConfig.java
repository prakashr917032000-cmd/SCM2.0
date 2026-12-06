package com.scm.prakash.config;

import java.io.IOException;

import javax.security.sasl.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration 
public class SecurityConfig {
   // user create and login java code with in memory service
// ye kabhi v use nahi karna hai
//    @Bean
//    public UserDetailsService userDetailsService(){
//    UserDetails user1=User
//    .withDefaultPasswordEncoder()
//    .username("prakash")
//    .password("Prakashr@0234")
//    .roles("ADMIN","USER")
//    .build();
//     var inMemeoryUserDetailsManager=new InMemoryUserDetailsManager(user1);
//     return inMemeoryUserDetailsManager;
//    }

@Autowired 
private SecurityCustomUserDetailService userDetailService;
@Autowired 
private OAuthAuthenticationSuccessHandler handler;
@Autowired 
private AuthFailtureHandler authFailtureHandler; 
@Bean 
public DaoAuthenticationProvider authenticationProvider(){
    DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider(userDetailService);
    //password encoder ka object
    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
    return daoAuthenticationProvider;
}

// kis route ko product karna or kisko public 
@Bean 
public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
    // configuration
    // urls configure kiay hai ki koun se public rangenge aur koun se private
    // rangenge
    httpSecurity.authorizeHttpRequests(authorize -> {
        // authorize.requestMatchers("/home", "/register", "/services").permitAll();
        authorize.requestMatchers("/user/**").authenticated();
        authorize.anyRequest().permitAll();
    });
    // form default login
    // agar hame kuch bhi change karna hua to hama yaha ayenge: form login se
    // related
    httpSecurity.formLogin((formLogin)->{
        formLogin.loginPage("/login");
        formLogin.loginProcessingUrl("/authenticate");
        formLogin.successForwardUrl("/user/profile");
       // formLogin.failureForwardUrl("/login?error=true");
       //formLogin.defaultSuccessUrl("/home");
        formLogin.usernameParameter("email");
        formLogin.passwordParameter("password");
      formLogin.failureHandler(authFailtureHandler);
      

    });
    httpSecurity.csrf(AbstractHttpConfigurer::disable);
  

    // oauth config
    httpSecurity.oauth2Login((oauth)->{
        oauth.loginPage("/login");
        oauth.successHandler(handler);
    });

      httpSecurity.logout((logoutForm)->{
        logoutForm.logoutUrl("/do-logout");
        logoutForm.logoutSuccessUrl("/login?logout=true");
    });
    return httpSecurity.build();
}

@Bean
public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}

}
