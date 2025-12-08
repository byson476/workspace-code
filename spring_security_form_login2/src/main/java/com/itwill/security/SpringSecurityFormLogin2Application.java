package com.itwill.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.itwill.security.user.entity.User;
import com.itwill.security.user.entity.UserAuthority;
import com.itwill.security.user.service.UserService;

@SpringBootApplication
public class SpringSecurityFormLogin2Application implements CommandLineRunner {
	@Autowired
	private UserService userService;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityFormLogin2Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		User user1 = User.builder()
				.userId("user1")
				.password(passwordEncoder.encode("1111"))
				.email("user1@gamil.com")
				.build();

		//userService.createUser(user1);

		User user2 = User.builder()
				.userId("user2")
				.password(passwordEncoder.encode("2222"))
				.email("user2@gamil.com")
				.build();

		//userService.createUser(user2);

		User admin = User.builder()
				.userId("admin")
				.password(passwordEncoder.encode("admin"))
				.email("admin@gamil.com")
				.build();
		admin.addAuthority(UserAuthority.builder()
				.authority("ROLE_ADMIN")
				.user(admin)
				.build());
		//userService.createUser(admin);

	}
}