# Spring Security – JWT 기반 `SecurityConfiguration` 상세 정리



```java
package com.springboot.security.config.security;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity(debug = true)
@PropertySource("jwt.properties")
public class SecurityConfiguration {

    private final JwtTokenProvider jwtTokenProvider;

    public SecurityConfiguration(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
        .httpBasic((httpBasicConfig) -> {
            httpBasicConfig.disable();
        })
        .csrf((csrfConfig) -> {
            csrfConfig.disable();
        })
        .sessionManagement((sessionManagementConfig) -> {
            sessionManagementConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        })
        .authorizeHttpRequests((authorizeHttpRequestsConfig) -> {
            authorizeHttpRequestsConfig.requestMatchers("/user/join",
                    "/user/login",
                    "/user/exception",
                    "/user/securityContext",
                    "/product/securityContext").permitAll();
            authorizeHttpRequestsConfig.requestMatchers(HttpMethod.GET, "/product/**").permitAll();
            authorizeHttpRequestsConfig.requestMatchers("**exception**").permitAll();
            authorizeHttpRequestsConfig.anyRequest().hasAnyRole("ADMIN");
        })
        .exceptionHandling((exceptionHandlingConfig) -> {
            exceptionHandlingConfig.accessDeniedHandler(new CustomAccessDeniedHandler());
            exceptionHandlingConfig.authenticationEntryPoint(new CustomAuthenticationEntryPoint());

        })
        .addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider),
                UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (webSecurity) -> {
            webSecurity.ignoring().requestMatchers("/swagger-ui/**",
                    "/v3/api-docs/**",
                    "/swagger-ui.html");
            webSecurity.ignoring().requestMatchers(PathRequest.toStaticResources().atCommonLocations());
        };
    }

}
```

---

## 1. 클래스 레벨 설정

### 1️⃣ `@Configuration`

- 이 클래스를 **스프링 설정 클래스**로 등록.
- 내부의 `@Bean` 메서드들을 스프링 컨테이너에 등록해줌.

### 2️⃣ `@EnableWebSecurity(debug = true)`

- Spring Security 설정을 활성화.
- `debug = true`  
  - Security FilterChain 동작 로그를 자세하게 확인 가능.
  - 개발/학습 단계에서 필터 흐름을 이해하기 좋지만, **운영에서는 반드시 false** 로 변경해야 함.

### 3️⃣ `@PropertySource("jwt.properties")`

- `jwt.properties` 파일을 읽어서
  - `@Value("${jwt.secret}")` 같은 방식으로 프로퍼티를 주입 가능.
- JWT 시크릿 키, 만료시간 등의 설정을 외부화.

---

## 2. 생성자 주입 – `JwtTokenProvider`

```java
private final JwtTokenProvider jwtTokenProvider;

public SecurityConfiguration(JwtTokenProvider jwtTokenProvider) {
    this.jwtTokenProvider = jwtTokenProvider;
}
```

- `JwtTokenProvider`는
  - 토큰 생성(create), 검증(validate), Claims 파싱 등을 담당하는 **유틸/서비스 클래스**.
- `final` + 생성자 주입
  - 의존성 불변성 보장
  - 테스트/리팩토링에 유리.

---

## 3. `SecurityFilterChain` – 핵심 보안 설정

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
    ...
    return httpSecurity.build();
}
```

- Spring Security 5.7+ 이후 `WebSecurityConfigurerAdapter` 대신 **추천되는 방식**.
- `HttpSecurity`를 통해
  - 인증 방식, 세션 정책, URL별 인가 정책, 예외 핸들링, 필터 추가 등을 모두 설정.

---

## 3-1. HTTP Basic 인증 비활성화

```java
httpSecurity.httpBasic((httpBasicConfig) -> {
    httpBasicConfig.disable();
})
```

- `httpBasic()` : 브라우저에서 뜨는 기본 로그인 팝업 방식(**Basic Auth**).
- 우리는 **JWT + REST API** 방식이라
  - 화면 로그인폼이 아닌, 대부분 **JSON 요청**으로 로그인 처리.
  - 따라서 `httpBasic`은 사용하지 않으므로 `disable()` 처리.

> ✅ 정리  
> - Basic Auth : `Authorization: Basic xxx` 헤더 기반  
> - 우리는 `Authorization: Bearer <JWT>` 방식 사용 → BasicAuth 비활성화

---

## 3-2. CSRF 비활성화

```java
.csrf((csrfConfig) -> {
    csrfConfig.disable();
})
```

- CSRF(Cross-Site Request Forgery) 공격 방어 기능.
- 전통적인 웹 앱(서버사이드 템플릿, 세션 기반 로그인)에서는 **필수**.
- 하지만
  - JWT는 **서버에 세션 상태가 없음(Stateless)**
  - 보통 **쿠키 대신 Authorization 헤더로 토큰 전송**
- 이런 구조에서는 **CSRF 보호 의미가 거의 없어** 비활성화하는 것이 일반적.

> ⚠ 운영에서는 무조건 disable이 정답은 아니지만,  
> **JWT + REST API + 비쿠키 기반 인증**이면 비활성화가 일반적인 패턴.

---

## 3-3. 세션 사용 안 함 – `STATELESS`

```java
.sessionManagement((sessionManagementConfig) -> {
    sessionManagementConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
})
```

- `SessionCreationPolicy.STATELESS` : **서버가 HTTP 세션을 생성하지 않음**.
- 모든 요청은 **JWT 토큰에 담긴 정보만으로 인증/인가**를 수행.
- 장점
  - 서버 확장성(수평 확장)에 유리
  - 세션 저장소 필요 없음 (Redis, DB 등 불필요)
- 특징
  - `SecurityContext`도 매 요청마다 토큰에서 재구성.
  - 로그인해도 `sessionId`에 의존하지 않음.

---

## 3-4. URL별 인가(Authorization) 정책

```java
.authorizeHttpRequests((authorizeHttpRequestsConfig) -> {
    authorizeHttpRequestsConfig.requestMatchers("/user/join",
            "/user/login",
            "/user/exception",
            "/user/securityContext",
            "/product/securityContext").permitAll();

    authorizeHttpRequestsConfig.requestMatchers(HttpMethod.GET, "/product/**").permitAll();
    authorizeHttpRequestsConfig.requestMatchers("**exception**").permitAll();

    authorizeHttpRequestsConfig.anyRequest().hasAnyRole("ADMIN");
})
```

### 1️⃣ `permitAll()` URL들

```java
authorizeHttpRequestsConfig.requestMatchers("/user/join",
        "/user/login",
        "/user/exception",
        "/user/securityContext",
        "/product/securityContext").permitAll();
```

- `/user/join` : 회원가입은 로그인 안 한 사용자도 가능해야 함.
- `/user/login` : 로그인 API도 인증 없이 접근 가능해야 함.
- `/user/exception` : 예외 처리 테스트용/공용 엔드포인트일 가능성.
- `/user/securityContext` : **보안 컨텍스트 테스트/강의용**으로 보이므로 열어둔 듯.
- `/product/securityContext` : 마찬가지로 product 쪽 securityContext 확인용.

> 👉 공통 포인트 :  
> 이 URL들은 **"로그인 전"에도 접근 가능해야 하므로 `permitAll()`**  

### 2️⃣ GET `/product/**` 는 모두 허용

```java
authorizeHttpRequestsConfig.requestMatchers(HttpMethod.GET, "/product/**").permitAll();
```

- HTTP 메서드를 기준으로 권한 나누기.
- `GET /product/1`, `GET /product/list` 등은 **조회 용도** → 누구나 접근 가능.
- 반대로
  - `POST /product`, `PUT /product/1`, `DELETE /product/1` 등은  
    `anyRequest().hasAnyRole("ADMIN")` 규칙에 걸려서 **관리자만 허용**.

> ✅ 패턴 정리  
> - 일반 사용자: 상품 조회까지만 가능  
> - 관리자(ROLE_ADMIN): 상품 등록/수정/삭제까지 가능

### 3️⃣ `"**exception**"` 패턴 허용

```java
authorizeHttpRequestsConfig.requestMatchers("**exception**").permitAll();
```

- URL 안에 `exception` 이라는 단어가 포함된 요청을 모두 허용.
  - 예) `/user/exception`, `/api/exception-test`, `/error/exception/info` 등
- 주로
  - 예외 테스트용 API
  - 공용 에러 페이지
  등에 대한 접근 보장을 위한 설정 같음.

### 4️⃣ 나머지 모든 요청 – `ADMIN` 권한 필요

```java
authorizeHttpRequestsConfig.anyRequest().hasAnyRole("ADMIN");
```

- 위에서 명시적으로 허용되지 않은 모든 URL은
  - Spring Security의 `Role` 기준으로 `ROLE_ADMIN` 을 가진 사용자만 허용.
- 내부적으로
  - `hasAnyRole("ADMIN")` → 실제 권한 문자열은 `"ROLE_ADMIN"` 으로 매칭.

> 🔑 여기까지 인가 정책 한 줄 요약  
> - 회원가입/로그인/테스트 URL → 누구나 접근 가능  
> - `GET /product/**` → 누구나 접근 가능  
> - 그 외 모든 API → `ROLE_ADMIN` 권한 사용자만 접근 가능

---

## 3-5. 예외 처리(AccessDenied / AuthenticationEntryPoint)

```java
.exceptionHandling((exceptionHandlingConfig) -> {
    exceptionHandlingConfig.accessDeniedHandler(new CustomAccessDeniedHandler());
    exceptionHandlingConfig.authenticationEntryPoint(new CustomAuthenticationEntryPoint());
})
```

### 1️⃣ `CustomAccessDeniedHandler`

- 상황: ✅ 로그인은 했지만, ❌ 권한(ROLE)이 부족한 경우
  - 예) `ROLE_USER`가 `/admin/**` 에 접근할 때
- HTTP Status : 보통 **403 Forbidden**
- Custom Handler에서 하는 역할 예시
  - JSON 형태 응답 반환
  - `{"code": "ACCESS_DENIED", "message": "권한이 없습니다."}`
  - 혹은 `/access-denied` 페이지로 리다이렉트

### 2️⃣ `CustomAuthenticationEntryPoint`

- 상황: ❌ 아예 인증(JWT)이 없거나, ❌ 토큰이 유효하지 않은 경우
  - 예) Authorization 헤더 없음, 만료된 토큰, 잘못된 서명 등
- HTTP Status : 보통 **401 Unauthorized**
- JWT 기반 API에서 매우 중요
  - “로그인 다시 해주세요”, “토큰이 만료되었습니다.” 등을 명확하게 응답 가능.

> 🎯 둘의 차이 꼭 기억하기  
> - **EntryPoint (401)** : “너는 아직 로그인(인증)도 안 했어”  
> - **AccessDenied (403)** : “로그인(인증)은 했는데, 이 URL에 대한 권한이 없어”

---

## 3-6. JWT 인증 필터 등록 – `addFilterBefore`

```java
.addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider),
        UsernamePasswordAuthenticationFilter.class);
```

- `JwtAuthenticationFilter`  
  - 매 요청마다 `Authorization: Bearer <token>` 헤더를 확인해
    - 토큰 유효성 검사 → 통과 시 → `SecurityContext`에 인증 정보 저장.
- `addFilterBefore(커스텀필터, 기준필터.class)`
  - 여기서는 `UsernamePasswordAuthenticationFilter` 앞에 배치.
  - 즉, **폼 로그인 기반 인증 처리 전에 JWT로 먼저 인증을 시도**.

> ✅ 요청 흐름 예시  
> 1. 클라이언트가 `/product/list` 요청 + `Authorization: Bearer xxx` 헤더 전송  
> 2. `JwtAuthenticationFilter`에서 토큰 파싱 & 검증  
> 3. 유효하면 `UsernamePasswordAuthenticationToken` 을 생성하여 SecurityContext에 저장  
> 4. 이후 컨트롤러에서 `@AuthenticationPrincipal` 등으로 사용자 정보 사용 가능

---

## 4. `WebSecurityCustomizer` – 보안 필터 자체에서 제외할 URL

```java
@Bean
public WebSecurityCustomizer webSecurityCustomizer() {
    return (webSecurity) -> {
        webSecurity.ignoring().requestMatchers("/swagger-ui/**",
                "/v3/api-docs/**",
                "/swagger-ui.html");
        webSecurity.ignoring().requestMatchers(PathRequest.toStaticResources().atCommonLocations());
    };
}
```

### 4-1. Swagger 문서 예외 처리

```java
webSecurity.ignoring().requestMatchers("/swagger-ui/**",
        "/v3/api-docs/**",
        "/swagger-ui.html");
```

- Swagger UI, OpenAPI Docs URL들은 **보안 필터를 완전히 타지 않게** 설정.
  - 개발/테스트 편의를 위한 설정.
  - 실 운영에서는
    - 보안이 필요한 경우 Swagger URL도 Security 대상에 포함시키고,
    - 관리자에게만 허용하도록 하는 것이 일반적.

### 4-2. 정적 리소스 예외 처리

```java
webSecurity.ignoring().requestMatchers(PathRequest.toStaticResources().atCommonLocations());
```

- `/css/**`, `/js/**`, `/images/**`, `/webjars/**` 등 정적 리소스 패턴을 자동으로 포함.
- 정적 리소스는
  - 굳이 Security FilterChain을 탈 필요가 없음.
  - 성능상 이점 + 로그 깔끔해짐.

> 🔎 참고  
> `ignoring()`에 등록된 URL들은 **Security 필터를 완전히 거치지 않으므로**,  
> `permitAll()` 과는 다르게 **보안 체인 밖에 있다**고 이해하면 됨.

---

## 5. JWT 기반 전체 흐름 요약

아래는 JWT + Spring Security 구성에서 요청이 처리되는 전체 시나리오입니다.

1. 클라이언트 로그인 요청 (`POST /user/login`)
   - 아이디/비밀번호 검증 후, 서버에서 JWT 발급
   - 응답 바디 또는 헤더에 `accessToken` 반환

2. 인증이 필요한 API 요청 시
   - `Authorization: Bearer <JWT>` 헤더로 요청 전송

3. 서버에서 요청 수신 → Security FilterChain 통과
   - `JwtAuthenticationFilter`에서 토큰 검증
   - 유효한 토큰이면 인증 객체 생성 후 `SecurityContext`에 저장

4. `authorizeHttpRequests` 에서 URL + 권한 조합 확인
   - 조건 만족 → Controller 진입
   - 인증 누락/실패 → `CustomAuthenticationEntryPoint` (401)
   - 권한 부족 → `CustomAccessDeniedHandler` (403)

5. 응답 반환

---

## 6. 정리

- `@EnableWebSecurity(debug = true)` : 필터 체인 로그 확인용 (개발 단계 전용)
- `SessionCreationPolicy.STATELESS` : 세션 상태 없이 JWT만으로 인증
- `permitAll()` vs `ignoring()` 차이
- `hasAnyRole("ADMIN")` → 내부적으로는 `ROLE_ADMIN` 과 매칭
- `AuthenticationEntryPoint` (401) vs `AccessDeniedHandler` (403)
- `addFilterBefore(JwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)`  
  → “폼 로그인 필터 전에 JWT 필터”

---


