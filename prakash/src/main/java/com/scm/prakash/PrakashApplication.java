package com.scm.prakash;

import java.util.List;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.scm.prakash.entities.User;
import com.scm.prakash.helpers.AppConstants;
import com.scm.prakash.repositories.UserRepo;

@SpringBootApplication
public class PrakashApplication implements CommandLineRunner {

	private final UserRepo userRepo;
	private final PasswordEncoder passwordEncoder;

	public PrakashApplication(UserRepo userRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
	}

	public static void main(String[] args) {
		SpringApplication.run(PrakashApplication.class, args);
	}

	@Override
	public void run(String... args) {
		if (userRepo.findByEmail("admin@gmail.com").isEmpty()) {
			User user = new User();
			user.setUserId(UUID.randomUUID().toString());
			user.setName("admin");
			user.setEmail("admin@gmail.com");
			user.setPassword(passwordEncoder.encode("admin"));
			user.setRollList(List.of(AppConstants.ROLE_USER));
			user.setEmailVerified(true);
			user.setEnable(true);
			user.setAbout("This is Dummy user created initially");
			user.setPhoneVerified(true);

		userRepo.findByEmail("admin@gmail.com").ifPresentOrElse((user1)->{}, ()->{
			userRepo.save(user);
		});
		}

		System.out.println("SCM project is start from here");
	}
}
