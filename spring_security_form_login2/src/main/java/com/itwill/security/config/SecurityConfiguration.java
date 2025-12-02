package com.itwill.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.itwill.security.config.handler.CustomAccessDeniedHandler;
import com.itwill.security.config.handler.CustomAuthenticationFailureHandler;
import com.itwill.security.config.handler.CustomAuthenticationSuccessHandler;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity(debug = true)
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfiguration {

	@Autowired
	UserDetailsService userDetailsService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

		httpSecurity.authorizeHttpRequests((auth) -> {
			auth.requestMatchers("/index", "/login-form", "/", "/authentication", "/context")
					.permitAll()
					.anyRequest().authenticated();
		});

		httpSecurity.formLogin((form) -> {
			form.loginPage("/login-form")
					.loginProcessingUrl("/login")
					.successHandler(authenticationSuccessHandler())
					.failureHandler(authenticationFailureHandler())
					.usernameParameter("username")
					.passwordParameter("password")
					.permitAll();
		});
		httpSecurity.logout((logout) -> {
			logout.logoutUrl("/logout")
					.logoutSuccessUrl("/");
		});
		httpSecurity.exceptionHandling((exception) -> {
			exception.accessDeniedHandler(new CustomAccessDeniedHandler("/access-denied"));
		});
		httpSecurity.userDetailsService(userDetailsService);
		return httpSecurity.build();
	}

	@Bean
	public AuthenticationSuccessHandler authenticationSuccessHandler() {
		return new CustomAuthenticationSuccessHandler();
	}

	@Bean
	public AuthenticationFailureHandler authenticationFailureHandler() {
		return new CustomAuthenticationFailureHandler();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return (t) -> {
			t.ignoring().requestMatchers(PathRequest.toStaticResources().atCommonLocations());
		};
	}

}
