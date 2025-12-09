🔐 Spring Security JWT 기반 설정 문서

이 문서는 Spring Security를 사용한 JWT 기반 REST API 보안 설정을 설명합니다.
기반 코드는 SecurityConfiguration 클래스입니다.

📌 주요 설정 요약
설정 항목	설명
HTTP Basic 비활성화	REST에서 사용 불필요
CSRF 비활성화	세션 없이 JWT 인증 사용
세션 미사용	STATELESS 설정
접근 제어	일부 URL 허용, 나머지는 ADMIN 권한 필요
JWT 인증 필터 적용	UsernamePasswordAuthenticationFilter 이전에 JWT 필터 추가
예외 처리	AccessDenied, AuthenticationEntryPoint 적용
Swagger 접근 허용	테스트 편의성 확보
🧱 코드 분석
1️⃣ 기본 설정 및 구성 요소 주입
@Configuration
@EnableWebSecurity(debug = true)
@PropertySource("jwt.properties")
public class SecurityConfiguration {

    private final JwtTokenProvider jwtTokenProvider;

    public SecurityConfiguration(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }


Spring Security 디버그 모드 활성화 → 필터 흐름 확인 용이

jwt.properties 설정 파일 로드

2️⃣ HttpSecurity 설정
(1) HTTP Basic 비활성화
httpSecurity.httpBasic(httpBasicConfig -> httpBasicConfig.disable());


브라우저 팝업 인증 창 방지

(2) CSRF 비활성화
httpSecurity.csrf(csrfConfig -> csrfConfig.disable());


JWT는 상태가 없고 CSRF 보호 불필요

(3) 세션 비활성화
httpSecurity.sessionManagement(sessionConfig ->
    sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
);


JWT 인증 → 서버 세션 유지 X

3️⃣ URL 인가 정책
authorizeHttpRequestsConfig.requestMatchers(
    "/user/join", "/user/login",
    "/user/exception", "/user/securityContext",
    "/product/securityContext"
).permitAll();
authorizeHttpRequestsConfig.requestMatchers(HttpMethod.GET, "/product/**").permitAll();
authorizeHttpRequestsConfig.requestMatchers("**exception**").permitAll();

// 나머지 요청은 ADMIN 권한 필요
authorizeHttpRequestsConfig.anyRequest().hasAnyRole("ADMIN");

URL 패턴	접근 권한
회원가입 / 로그인	전체 허용
/product/** GET 요청	전체 허용
예외 처리 관련 URL	전체 허용
그 외 모든 요청	ROLE_ADMIN 필요
4️⃣ 예외 처리
exceptionHandlingConfig.accessDeniedHandler(new CustomAccessDeniedHandler());
exceptionHandlingConfig.authenticationEntryPoint(new CustomAuthenticationEntryPoint());


권한 부족 시 → Custom AccessDeniedHandler

인증 실패 시 → Custom AuthenticationEntryPoint

5️⃣ JWT 인증 필터 추가
.addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider),
    UsernamePasswordAuthenticationFilter.class
);


기본 로그인 필터보다 먼저 JWT 인증을 진행

🧩 Swagger 접근 허용
@Bean
public WebSecurityCustomizer webSecurityCustomizer() {
    return (webSecurity) -> {
        webSecurity.ignoring().requestMatchers(
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-ui.html"
        );
        webSecurity.ignoring().requestMatchers(PathRequest.toStaticResources().atCommonLocations());
    };
}


Swagger UI/API 문서 → 인증/X

정적 리소스 접근 → 인증/X

🏁 전체 흐름도
요청
 ↓
JwtAuthenticationFilter (JWT 인증)
 ↓
Security Filter Chain 인가 정책 적용
 ↓
예외 발생 시 Custom Handler 동작
 ↓
Controller 접근

✨ 요약
특징	값
인증 방식	JWT
세션 정책	STATELESS
보안 강화 요소	사용자 정의 인증/인가 실패 처리
개발 편의 요소	Swagger 인증 제외