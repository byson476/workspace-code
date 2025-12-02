
# Spring Security Form Login 처리 과정

이 문서는 Spring Security의 Form Login 인증 과정 전체 흐름을 정리한 것입니다.

---

## 🌐 전체 처리 흐름 요약

```
[사용자] 
   ↓ 로그인 요청 POST /login
[UsernamePasswordAuthenticationFilter]
   ↓ AuthenticationManager 인증 요청
[DaoAuthenticationProvider]
   ↓ UserDetailsService 로 사용자 조회
[UserDetails DB 조회]
   ↓ PasswordEncoder 로 비번 검증
  ┌─────────────────────┐
성공                    실패
  ↓                      ↓
SecurityContext 저장  FailureHandler 실행
  ↓                      ↓
SuccessHandler 실행    /login-form?error=true
  ↓
리다이렉트 ("/" 또는 SavedRequest)
```

---

## 1️⃣ 로그인 페이지 접속

```
GET /login-form
```

로그인 화면을 표시하며 사용자가 아이디/비밀번호를 입력합니다.

```html
<form action="/login" method="post">
    <input type="text" name="username"/>
    <input type="password" name="password"/>
</form>
```

---

## 2️⃣ 로그인 요청 전송

사용자가 form을 제출 → Security 필터에서 가로챔

```
POST /login
```

- 처리 필터: `UsernamePasswordAuthenticationFilter`

---

## 3️⃣ AuthenticationManager 인증 수행

- `AuthenticationManager`가 인증 처리 위임
- 기본적으로 `DaoAuthenticationProvider` 사용

---

## 4️⃣ 사용자 검증 및 비밀번호 확인

| 구성 요소 | 역할 |
|--------|-----|
| `UserDetailsService` | DB에서 사용자 정보 조회 |
| `PasswordEncoder` | 입력 비번과 저장 비번 비교 |

인증 성공 시:

✔ 인증 정보 `SecurityContextHolder` 저장  
✔ 세션(JSESSIONID) 쿠키로 인증 상태 유지

---

## 5️⃣ 인증 성공/실패 처리

| 상황 | 결과 |
|-----|-----|
| 성공 | SuccessHandler → 로그인 성공 URL로 이동 |
| 실패 | FailureHandler → `/login-form?error=true` |

🎯 `.defaultSuccessUrl("/", false)` 사용 시  
→ 원래 접근하려던 URL(SavedRequest)로 자동 복귀

---

## 📌 Security 설정 핵심 코드 예시

```java
http.formLogin(form -> form
    .loginPage("/login-form")
    .loginProcessingUrl("/login")
    .defaultSuccessUrl("/", false)
    .failureUrl("/login-form?error=true")
    .usernameParameter("username")
    .passwordParameter("password")
);
```

---

## 🔐 핵심 결론

| 정리 포인트 |
|-----|
| Form Login은 Filter 기반 요청 처리 |
| AuthenticationProvider에서 실제 인증 수행 |
| 세션 기반 인증 유지 |
| Success/Failure Handler로 처리 제어 가능 |

---

## 🚀 확장 가능 기능

| 기능 | 설명 |
|------|------|
| JWT 로그인 전환 | API 보안 강화 |
| 예외별 메시지 처리 | FailureHandler 커스터마이징 |
| Role 기반 리다이렉트 | SuccessHandler 커스터마이징 |
| Swagger에서 로그인 테스트 | REST 로그인 API 추가 |

---

이 자료는 교육 및 사내 문서에 바로 활용할 수 있도록 구성하였습니다.
