package com.scm.prakash.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.prakash.entities.User;
import com.scm.prakash.helpers.Helper;
import com.scm.prakash.services.UserService;

@ControllerAdvice 
public class RootController {
    @Autowired 
    private UserService userService;
    private  Logger logger=LoggerFactory.getLogger(this.getClass());
    @ModelAttribute 
    public void addLoggedInUserInfromation(Model model,Authentication authentication){
        if(authentication==null){
            return ;
        }
        if(!authentication.isAuthenticated()){
            return;
        }
         // when user login then fetch user data

        System.out.println("Adding logged in user information to the model");
   String username=Helper.getEmailOfLoggedInUser(authentication);

logger.info("User logged in : "+username);
   // db se data ko fetch :get user from db :email,name ,address
    User user=userService.getUserByEmail(username);

    if(user==null){
        return;
    }

    System.out.println(user);
    
         System.out.println(user.getName());
        System.out.println(user.getEmail());

        model.addAttribute("loggedInUser", user);

    
       

    }
    
}
