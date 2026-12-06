package com.scm.prakash.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/contacts/{id}")
    public ResponseEntity<Map<String, Object>> getContact(@PathVariable String id) {
        Contact contact = contactService.getById(id);
        Map<String, Object> data = new HashMap<>();
        data.put("name", contact.getName());
        data.put("email", contact.getEmail());
        data.put("phoneNumber", contact.getPhoneNumber());
        data.put("address", contact.getAddress());
        data.put("description", contact.getDescription());
        data.put("picture", contact.getPicture());
        data.put("favorite", contact.isFavorite());
        data.put("websiteLink", contact.getWebsiteLink());
        data.put("linkedInLink", contact.getLinkedInLink());
        return ResponseEntity.ok(data);
    }
}
