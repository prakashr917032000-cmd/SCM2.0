package com.scm.prakash.imp;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.scm.prakash.entities.User;
import com.scm.prakash.helpers.AppConstants;
import com.scm.prakash.helpers.Helper;
import com.scm.prakash.helpers.ResourceNotFoundException;
import com.scm.prakash.repositories.UserRepo;
import com.scm.prakash.services.EmailService;
import com.scm.prakash.services.UserService;
@Service 
public class UserServiceImpl implements  UserService{
    @Autowired 
  private  UserRepo userRepo;
  @Autowired 
  private PasswordEncoder passwordEncoder;
    private  Logger logger=LoggerFactory.getLogger(this.getClass());
  @Autowired 
    private  EmailService emailService; 
    @Autowired
     private Helper helper;

    @Override
    public void deleteUser(String id) {
  User user2= userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));
     userRepo.delete(user2);
        
    }

    @Override
    public List<User> getAllUsers() {
      return userRepo.findAll();
    }

    @Override
    public Optional<User> getUserById(String id) {
       return userRepo.findById(id);
    }

    @Override
    public boolean isUserExist(String userId) {
       User user2=userRepo.findById(userId).orElse(null);
       return user2!=null ? true:false;
    }

    @Override
    public boolean isUserExistByEmail(String email) {
     User user=userRepo.findByEmail(email).orElse(null);
     return user !=null ? true:false;
    }

    @Override
    @Transactional
    public User saveUser(User user) {
        String userId=UUID.randomUUID().toString();
        user.setUserId(userId);
        //password encode
        //user.setPassword(userId)
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // set user role
        user.setRollList(List.of(AppConstants.ROLE_USER));
        logger.info(user.getProvider().toString());
        
     
       String emailToken=UUID.randomUUID().toString();
       user.setEmailToken(emailToken);
         User savedUser= userRepo.save(user);
      String emailLink=helper.getLinkForEmailVerification(emailToken);
      emailService.sendEmail(savedUser.getEmail(), "verify Account: smart contact Manager", emailLink);
      return savedUser;
    }

    @Override
    public Optional<User> updateUser(User user) {
      User user2= userRepo.findById(user.getUserId()).orElseThrow(()->new ResourceNotFoundException("User not found"));
      //update karenge user2 from user
      user2.setName(user.getName());
      user2.setEmail(user.getEmail());
      user2.setPassword(user.getPassword());
      user2.setAbout(user.getAbout());
      user2.setPhoneNumber(user.getPhoneNumber());
      user2.setProfilePic(user.getProfilePic());
      user2.setEnable(user.isEnable());
      user2.setEmailVerified(user.isEmailVerified());
      user2.setPhoneVerified(user.isPhoneVerified());
      user2.setProvider(user.getProvider());
      user2.setProviderUserId(user.getProviderUserId());

  
      User user3=userRepo.save(user2);
      return Optional.ofNullable(user3);

    }

    @Override
    public User getUserByEmail(String email) {
     return userRepo.findByEmail(email).orElse(null);
    }
    
}
