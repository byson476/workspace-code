package com.itwill.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.itwill.security.user.dto.UserAuthorityDto;
import com.itwill.security.user.dto.UserDto;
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

		UserDto userDto1 = UserDto.builder()
				.userId("user1")
				.password(passwordEncoder.encode("1111"))
				.name("유저1")
				.email("user1@gamil.com")
				//.authorities(List.of(UserAuthorityDto.builder().authority("ROLE_USER").build()))
				.build();

		userService.createUser(userDto1);
		UserDto userDto2 = UserDto.builder()
				.userId("user2")
				.password(passwordEncoder.encode("2222"))
				.name("유저2")
				.email("user2@gamil.com")
				//.authorities(List.of(UserAuthorityDto.builder().authority("ROLE_USER").build()))
				.build();

		userService.createUser(userDto2);

		UserDto userDto3 = UserDto.builder()
				.userId("admin")
				.password(passwordEncoder.encode("admin"))
				.name("어드민")
				.email("admin@gamil.com")
				.authorities(List.of(UserAuthorityDto.builder().authority("ROLE_ADMIN").build(),
									 UserAuthorityDto.builder().authority("ROLE_USER").build(),
									 UserAuthorityDto.builder().authority("ROLE_MANAGER").build()))
				.build();

		userService.createUser(userDto3);

	

	}
}