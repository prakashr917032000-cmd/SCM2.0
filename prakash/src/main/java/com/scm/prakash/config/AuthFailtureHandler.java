package com.scm.prakash.config;

import java.io.IOException;

import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import com.scm.prakash.helpers.Message;
import com.scm.prakash.helpers.MessageType;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component 
public class AuthFailtureHandler implements AuthenticationFailureHandler {
   @Override 
   public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
    if(exception instanceof DisabledException){
        // user is disable
        HttpSession session = request.getSession();
        session.setAttribute("message",
            Message.builder().content("User is disable, Email for varification link is send your email").type(MessageType.red).build()
        );
        response.sendRedirect("/login");
    } else {
        response.sendRedirect("/login?error=true");
    }
   }
}
