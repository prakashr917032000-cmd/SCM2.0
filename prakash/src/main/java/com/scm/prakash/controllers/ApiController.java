package com.scm.prakash.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scm.prakash.entities.Contact;
import com.scm.prakash.services.ContactService;

@RestController
@RequestMapping("/api") 
public class ApiController {
    @Autowired 
    private ContactService contactService;

    // get Contact
    @GetMapping ("/contacts/{contactId}")
    public  Contact getContact(@PathVariable String contactId){
     return contactService.getById(contactId);
    }





    
}
