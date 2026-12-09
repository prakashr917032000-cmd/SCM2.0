package com.scm.prakash.helpers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Component
public class Helper {
    @Value("${server.baseUrl}")
    private String baseUrl;
  public  static  String getEmailOfLoggedInUser(Authentication authentication){
   // AuthenticatedPrincipal principal=(AuthenticatedPrincipal)authentication.getPrincipal();
 // agar emial is password se login kiya hai to :email kaise nikalnge
 if(authentication instanceof OAuth2AuthenticationToken){
   var aOAuth2AuthenticationToken=(OAuth2AuthenticationToken)authentication;
   var clientId=aOAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
var oauth2User=(OAuth2User)authentication.getPrincipal();
String username="";

   if(clientId.equalsIgnoreCase("google")){
     // sin with google kiya hai to kaise nikalege
     System.out.println("Getting email from google");
     username=oauth2User.getAttribute("email").toString();

   }
   else if(clientId.equalsIgnoreCase("github")){
      // sin with github kiya hai to kaise nikalege
     System.out.println("Getting email from github");
     username=oauth2User.getAttribute("email")!=null ?oauth2User.getAttribute("email").toString():oauth2User.getAttribute("login").toString() + "@gmail.com";
   }
 return username;
 



   // sin with linkdin kiya hai to kaise nikalege
    // sin with facebook kiya hai to kaise nikalege
 }
 else{
    System.out.println("Getting data from local database");
    return authentication.getName();
 }
  
  }  
 
  public  String getLinkForEmailVerification(String emailToken){
    String link=this.baseUrl + "/auth/verify-email?token=" + emailToken;
    return link;
  }

}
