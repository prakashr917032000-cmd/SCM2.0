package com.scm.prakash.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.scm.prakash.entities.Contact;
import com.scm.prakash.entities.User;

@Repository 
public interface ContactRepo extends JpaRepository<Contact,String> {
   // find the contact by user
   Page<Contact> findByUser(User user, Pageable pageable);

   // custom query method to get all contacts of a user
   @Query("SELECT c FROM Contact c WHERE c.user.id=:userId ")
   List<Contact> findByUserId(String userId);

   Page<Contact> findByUserAndNameContaining(User user, String nameKeyword, Pageable pageable);
   Page<Contact> findByUserAndEmailContaining(User user, String emailKeyword, Pageable pageable);
   Page<Contact> findByUserAndPhoneNumberContaining(User user, String phoneKeyword, Pageable pageable);

   Page<Contact> findByNameContaining(String nameKeyword, Pageable pageable);
   Page<Contact> findByEmailContaining(String emailKeyword, Pageable pageable);
   Page<Contact> findByPhoneNumberContaining(String phoneNumberKeyword, Pageable pageable);
}
