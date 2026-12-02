package com.scm.prakash.services;

import java.util.List;

import com.scm.prakash.entities.Contact;

public interface ContactService {
    // save contacts
    Contact save(Contact contact);

    //update contact
    Contact update(Contact contact);

    //get contacts
    List<Contact>getAll();


    // get contact by id
    Contact getById(String id);


    // delete contact
    void delete(String id);


    //search contact
    List<Contact>search(String name,String email,String phoneNumber);


    // get Contacts by userId
    List<Contact>getByUserId(String userId);
}
