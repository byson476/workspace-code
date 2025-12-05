package com.itwill.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.itwill.security.config.handler.CustomAccessDeniedHandler;
import com.itwill.security.config.handler.CustomAuthenticationFailureHandler;
import com.itwill.security.config.handler.CustomAuthenticationSuccessHandler;
import com.itwill.security.user.service.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity(debug = true)
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfiguration {

	@Autowired
	CustomUserDetailsService userDetailsService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

		httpSecurity
				// 1. URL 권한 설정
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(
								"/", // 메인 페이지
								"/index", // 인덱스 페이지
								"/login-form", // 로그인 페이지(누구나 접근 가능해야 함)
								"/access-denied", // 접근 거부 페이지는 모든 사용자 접근 가능

								//"/authentication", // 인증 정보 확인용 엔드포인트
								"/context", // 컨텍스트 정보 확인용
								"/principle", // Principal 정보 확인용
								"/css/**", "/js/**", "/images/**", "/webjars/**",
								"/swagger-ui/**","/v3/api-docs/**","/swagger-ui.html"// Swagger UI, Swagger API Docs,Swagger HTML
						).permitAll() // 위 URL들은 인증 없이 누구나 접근 가능
						.requestMatchers("/user-page").hasAnyRole("USER")// 로그인한 관리자 & 일반유져
						.requestMatchers("/admin-page").hasRole("ADMIN") // 로그인한 관리자
						.requestMatchers("/authentication").hasAnyRole("USER", "ADMIN") // 로그인한 관리자 & 일반유져
						.anyRequest().authenticated() // 그 외 모든 요청은 인증 필요
				)

				// 2. 로그인 설정
				.formLogin(form -> form
						.loginPage("/login-form") // 커스텀 로그인 페이지 URL
						.loginProcessingUrl("/login") // 로그인 요청이 들어오는 URL (POST)
						.successHandler(authenticationSuccessHandler()) // 로그인 성공 시 처리할 핸들러
						.failureHandler(authenticationFailureHandler()) // 로그인 실패 시 처리할 핸들러
						.usernameParameter("username") // 로그인 form의 username 필드 이름
						.passwordParameter("password") // 로그인 form의 password 필드 이름
						.permitAll() // 로그인 관련 URL은 모두 접근 허용
				)

				// 3. 로그아웃 설정
				.logout(logout -> logout
						.logoutUrl("/logout") // 로그아웃 요청 URL
						.logoutSuccessUrl("/") // 로그아웃 성공 후 이동할 페이지
						.permitAll() // 로그아웃은 누구나 요청 가능
				)

				// 4. 예외(권한 부족) 처리
				.exceptionHandling(exception -> {
					// 권한 부족(403 Forbidden) 발생 시 이동할 페이지 지정
					exception.accessDeniedHandler(new CustomAccessDeniedHandler("/access-denied"));
				})

				// 5.사용자 정보 제공 서비스 설정 (UserDetailsService 구현체 등록)
				.userDetailsService(userDetailsService);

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
		return (webSecurity) -> {
			webSecurity
					.ignoring()
					// ⭐ Spring Boot 기본 정적 리소스 경로를 Security Filter에서 완전히 제외
					// static, public, resources, META-INF/resources 내 정적 파일이 해당
					//
					// 예시:
					// /css/**, /js/**, /images/**, /webjars/**
					// favicon.ico
					//
					// ✔️ permitAll() 과 차이점
					// permitAll() : SecurityFilterChain은 거치나 인증/인가만 검사 안 함
					// ignoring() : SecurityFilter 자체를 아예 타지 않음 → 성능 향상
					.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**")
					.requestMatchers(PathRequest.toStaticResources().atCommonLocations());
		};
	}
}
