package com.scm.prakash.controllers;

import java.security.Principal;

import com.scm.prakash.entities.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.prakash.helpers.Helper;
import com.scm.prakash.services.UserService;

@Controller 
@RequestMapping("/user")
public class UserController {
    @Autowired 
    private UserService userService;
    private Logger logger=LoggerFactory.getLogger(UserController.class);
      


    // user dashboard page
    @RequestMapping(value ="/dashboard")
    public String userDashboard(){
        System.out.println("User dashboard");
        return "user/dashboard";
    }


     // user profile page
    @RequestMapping(value ="/profile")
    public String userProfile(Model model,   Authentication authentication){
  
        return "user/profile";
    }


    //user add contacts page



    //user view contacts


    //user edit contact


    //user delete contact


    //user search contact
    
}
