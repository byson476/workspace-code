package com.itwill.security.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import com.itwill.security.config.handler.CustomAccessDeniedHandler;
import com.itwill.security.config.handler.CustomAuthenticationFailureHandler;
import com.itwill.security.config.handler.CustomAuthenticationSuccessHandler;
import com.itwill.security.user.service.CustomUserDetailsService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
                                                // ✅ 완전 공개(누구나 접근 가능)
                                                .requestMatchers(
                                                                "/",
                                                                "/index",
                                                                "/login-form",
                                                                "/access-denied",
                                                                "/authentication",
                                                                "/context",
                                                                "/principle")
                                                .permitAll()

                                                // ✅ 로그인한 사용자만 사용 가능한 진단용/테스트용 엔드포인트
                                                /*
                                                 * .requestMatchers(
                                                 * "/authentication",
                                                 * "/context",
                                                 * "/principle"
                                                 * ).authenticated()
                                                 */
                                                // ✅ ROLE_USER, ROLE_ADMIN 둘 다 접근 가능
                                                .requestMatchers("/user-page").hasAnyRole("USER", "ADMIN")

                                                // ✅ ROLE_ADMIN 만 접근 가능
                                                .requestMatchers("/admin-page").hasRole("ADMIN")

                                                // 나머지는 모두 인증 필요
                                                .anyRequest().authenticated())

                                // 2. 로그인 설정
                                .formLogin(form -> form
                                                .loginPage("/login-form")
                                                .loginProcessingUrl("/login")
                                                .successHandler(authenticationSuccessHandler())
                                                .failureHandler(authenticationFailureHandler())
                                                .usernameParameter("username")
                                                .passwordParameter("password")
                                                .permitAll())

                                // 3. 로그아웃 설정
                                .logout(logout -> logout
                                                .logoutUrl("/logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll())

                                // 4. 예외(권한 부족) 처리
                                .exceptionHandling(exception -> {
                                        exception.accessDeniedHandler(new CustomAccessDeniedHandler("/access-denied"));
                                })

                                // 5. 사용자 정보 서비스 설정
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
                                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html")// Swagger
                                                                                                                 // UI,
                                                                                                                 // Swagger
                                                                                                                 // API
                                                                                                                 // Docs,Swagger
                                                                                                                 // HTML
                                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations());
                };
        }
}
