package com.itwill;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringJpaApplication {

	public static void main(String[] args) {
		//System.setProperty("spring.profiles.active","guest");
		System.setProperty("spring.profiles.active","user");
		SpringApplication.run(SpringJpaApplication.class, args);
		
	}

}
