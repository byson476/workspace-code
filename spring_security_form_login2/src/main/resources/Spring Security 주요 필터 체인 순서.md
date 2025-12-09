# Spring Security 주요 필터 체인 순서 (대표적인 것들)

> Spring Security 6.x 기준, 자주 등장하는 필터들 위주 정리

요청(Request)은 아래와 같은 순서로 주요 보안 필터들을 통과합니다.

---

## 1. WebAsyncManagerIntegrationFilter

- Spring MVC의 `WebAsyncManager`와 `SecurityContext`를 연동
- 비동기 요청/DeferredResult/Callable 처리 중에도 `SecurityContext`가 유지되도록 해줌

---

## 2. SecurityContextPersistenceFilter

- HTTP 세션에서 `SecurityContext`를 꺼내와 **`SecurityContextHolder`에 채워 넣고**
- 요청이 끝난 뒤에는 다시 세션 등에 저장
- 한 요청 동안 사용할 `Authentication` 정보를 준비/정리하는 필터

---

## 3. HeaderWriterFilter

- 응답(Response)이 나가기 전에 보안 관련 HTTP 헤더 추가
- 예:  
  - `X-Frame-Options`  
  - `X-Content-Type-Options`  
  - `Strict-Transport-Security` (HSTS)  
- Security 설정에서 지정한 헤더 정책을 실제 응답에 반영하는 역할

---

## 4. CorsFilter (사용 시)

- 브라우저의 CORS 정책 처리
- 요청의 Origin, Method, Header 등을 검사하여 허용 여부 판단
- 허용되는 경우 CORS 관련 응답 헤더(`Access-Control-Allow-*`)를 추가
- `OPTIONS` 프리플라이트 요청도 여기서 처리

---

## 5. CsrfFilter

- `POST`, `PUT`, `DELETE` 등 **상태 변경 요청**에 대해 CSRF 토큰 검증
- 서버에 저장된 CSRF 토큰과 요청에서 넘어온 CSRF 토큰이 일치하는지 확인
- 일치하지 않으면 CSRF 공격으로 보고 요청 거부

---

## 6. LogoutFilter

- 요청 URL이 설정된 로그아웃 URL(기본 `/logout`)과 일치하는지 검사
- 로그아웃 요청이면:
  - 세션 무효화
  - `SecurityContext` 클리어
  - Remember-Me 쿠키 삭제
  - `LogoutSuccessHandler`를 통해 리다이렉트/응답 처리

---

## 7. OAuth2 관련 필터들 (사용 시)

- 예시:
  - `OAuth2AuthorizationRequestRedirectFilter`
  - `OAuth2LoginAuthenticationFilter`
  - `OidcAuthorizationCodeAuthenticationFilter`
- OAuth2/OIDC 로그인 및 Authorization Code 플로우 처리
- 외부 인증 서버와의 상호작용, 인가 코드 교환, 토큰 처리 등을 담당

---

## 8. UsernamePasswordAuthenticationFilter

- 폼 로그인 요청(기본 `/login` + `POST`)을 가로채서 처리
- `username`, `password` 파라미터를 읽어 `UsernamePasswordAuthenticationToken` 생성
- `AuthenticationManager`에게 인증 위임
- 인증 성공 시:
  - `SecurityContext`에 Authentication 저장
  - 로그인 성공 핸들러를 통해 원래 가려던 URL이나 지정된 페이지로 이동

---

## 9. ConcurrentSessionFilter

- `SessionRegistry`와 함께 동작
- 요청이 들어올 때 해당 세션이 **만료 상태인지** 확인
  - 동시 세션 제한 초과 등으로 만료된 세션인 경우
- 만료된 세션으로 요청이 오면:
  - 강제 로그아웃 처리
  - 세션 만료 URL로 리다이렉트

---

## 10. BearerTokenAuthenticationFilter (리소스 서버 설정 시)

- `Authorization: Bearer <token>` 헤더를 검사
- 토큰(JWT 또는 Opaque)을 추출하여 인증 토큰으로 감싸고 `AuthenticationManager`에 위임
- 주로 **OAuth2 Resource Server**에서 사용
- 토큰 검증은 `JwtDecoder`, `OpaqueTokenIntrospector` 등 구성에 따라 수행

---

## 11. BasicAuthenticationFilter (HTTP Basic 사용 시)

- `Authorization: Basic <base64(username:password)>` 헤더를 검사
- 디코딩하여 username/password를 추출
- `UsernamePasswordAuthenticationToken`으로 래핑하여 `AuthenticationManager`에 인증 위임
- 간단한 API 보호 등에 주로 사용

---

## 12. RequestCacheAwareFilter

- 인증이 필요해서 **예전에 튕겼던 요청**을 RequestCache에 저장/복원
- 로그인 성공 후:
  - 사용자가 원래 접근하려던 URL이 RequestCache에 있으면 그 URL로 리다이렉트
- 단순히 모든 요청을 캐싱하는 것이 아니라, **인증 과정과 연결된 요청 캐시** 담당

---

## 13. SecurityContextHolderAwareRequestFilter

- `HttpServletRequest`를 래핑하여 서블릿 표준 보안 API와 Spring Security를 연결
- 예:
  - `request.getUserPrincipal()` → `SecurityContext`의 Authentication 반환
  - `request.isUserInRole("ROLE_USER")` → Authentication의 권한 확인
- 서블릿 3 보안 스펙 메서드들을 Spring Security 기준으로 동작하게 해줌

---

## 14. AnonymousAuthenticationFilter

- 아직 `SecurityContext`에 Authentication이 없는 경우
- 익명 사용자를 나타내는 `AnonymousAuthenticationToken`을 넣어줌
- 이후 로직에서는 Authentication이 null이 아니라
  **“익명 or 실제 사용자” 둘 중 하나라는 전제를 할 수 있게 됨

---

## 15. SessionManagementFilter

- 주로 **로그인 시점(Session 인증 시점)**에 세션 관련 정책 적용
- 내부적으로 `SessionAuthenticationStrategy`를 호출하여:
  - 세션 고정 공격 방지 (세션 변경/재생성)
  - 세션 생성 정책
  - 동시 세션 제약 정책
  등을 실행

---

## 16. ExceptionTranslationFilter

- 이후 필터(특히 `FilterSecurityInterceptor`)에서 발생하는:
  - `AuthenticationException` (인증 필요)
  - `AccessDeniedException` (권한 부족)
  을 잡아서 처리
- 인증 필요 시:
  - 로그인 페이지로 리다이렉트 등 **인증 프로세스 시작**
- 권한 부족 시:
  - 403 응답, 에러 페이지 등으로 이동

---

## 17. FilterSecurityInterceptor

- **최종 보안 문지기(final gatekeeper)** 역할
- 요청 URL, HTTP 메서드 등과 매핑된 **보안 메타데이터(필요 권한)** 조회
- 현재 Authentication의 권한과 비교해 **접근 허용/거부** 결정
- 인가(Authorization) 단계의 핵심 필터
- 여기서 던져진 인증/인가 예외는 바로 앞의 `ExceptionTranslationFilter`가 처리

---

## 요약 흐름 

```text
SecurityContextPersistenceFilter
  → HeaderWriterFilter
  → CorsFilter
  → CsrfFilter
  → LogoutFilter
  → (폼/Basic/Bearer/OAuth2 인증 필터들)
  → ConcurrentSessionFilter
  → RequestCacheAwareFilter
  → SecurityContextHolderAwareRequestFilter
  → AnonymousAuthenticationFilter
  → SessionManagementFilter
  → ExceptionTranslationFilter
  → FilterSecurityInterceptor
  → Controller / Handler
