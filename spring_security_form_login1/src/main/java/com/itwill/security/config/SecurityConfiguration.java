package com.itwill.security.config;



import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity(debug = true)
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class SecurityConfiguration {
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		
		

		httpSecurity
				// 1. URL 권한 설정
				.authorizeHttpRequests((auth) -> auth
						.requestMatchers(
								"/",
								"/index",
								"/authentication",
								"/context",
								"/principle",
								"/access-denied" // 접근 거부 페이지는 누구나 볼 수 있게
								)
						.permitAll()
						.anyRequest().authenticated())

				// 2. 로그인 설정
				
				.formLogin(form -> form
						.loginPage("/login-form") // 커스텀 로그인 페이지
						.loginProcessingUrl("/login") // 로그인 처리 URL (폼 action)
						.defaultSuccessUrl("/", true) // 로그인 성공 시 항상 "/"로 이동
						//.failureUrl("/login-form?error=true") // 실패 시 파라미터와 함께 이동
						.usernameParameter("username1")// 아이디 파라미터 이름
						.passwordParameter("password1")// 패쓰워드 파라미터 이름
						.permitAll())
							
				// 3. 로그아웃 설정
				.logout(logout -> logout
						.logoutUrl("/logout") // 로그아웃 요청 URL
						.logoutSuccessUrl("/") // 로그아웃 후 이동할 URL
						.permitAll())

				// 4. 예외(권한 부족) 처리
				.exceptionHandling(exception -> exception
						.accessDeniedPage("/access-denied"));

		return httpSecurity.build();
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
					//.requestMatchers("/swagger-ui/**","/v3/api-docs/**","/swagger-ui.html")
					.requestMatchers(PathRequest.toStaticResources().atCommonLocations());
		};
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public InMemoryUserDetailsManager userDetailsService() {
		UserDetails user1 = User.withUsername("user1").password(passwordEncoder().encode("1111")).roles("USER").build();
		UserDetails user2 = User.withUsername("user2").password(passwordEncoder().encode("2222")).roles("USER").build();
		UserDetails admin = User.withUsername("admin").password(passwordEncoder().encode("admin")).roles("ADMIN").build();
		return new InMemoryUserDetailsManager(user1, user2, admin);
	}

}
