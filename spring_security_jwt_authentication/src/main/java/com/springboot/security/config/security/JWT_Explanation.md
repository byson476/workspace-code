# 🔐 JWT(Json Web Token) 



---

## 1️⃣ JWT란?

> **클라이언트가 인증을 증명하기 위해 서버에 전달하는 디지털 서명된 토큰**  
> 세션을 서버에 저장하지 않기 때문에 **Stateless 인증 방식** 구현에 사용됨.

### 📌 특징 요약

| 항목 | 설명 |
|------|------|
| 인증 정보 담김 | 클라이언트 스스로 인증을 증명 |
| 서버 메모리 사용 X | 세션 저장소 불필요 |
| 확장성 뛰어남 | 마이크로서비스 환경에 필수 |
| 탈취 위험 존재 | HTTPS 필수, 만료시간 짧게 설정 |
| 무효화 어려움 | 블랙리스트 전략 필요 |

---

## 2️⃣ JWT 토큰 구조

```text
xxxxx.yyyyy.zzzzz
│      │      └─ Signature(서명) : 위변조 방지
│      └─ Payload(정보) : 인증/권한 정보
└─ Header(타입/알고리즘)
```

| 부분 | Base64 URL-Safe Encoding | 내용 |
|------|------------------------|------|
| Header | ✔ | alg(암호화 알고리즘), typ(JWT) |
| Payload | ✔ | sub, exp, roles 등 Claims |
| Signature | ✖ | Header + Payload + Secret Key 서명값 |

### ✔ JWT 샘플 구조

```json
HEADER: {
  "alg": "HS256",
  "typ": "JWT"
}

PAYLOAD: {
  "sub": "guard",
  "roles": ["ROLE_USER"],
  "exp": 1733815200
}
```

서명(Signature)은
```
HMACSHA256( base64UrlEncode(header) + "." + base64UrlEncode(payload), secretKey )
```

---

## 3️⃣ Claims 정보

| Claim 이름 | 의미 | 비고 |
|-----------|------|------|
| `sub` | Subject(사용자 ID) | 필수 수준 |
| `exp` | 만료 시간(UnixTime) | 필수 |
| `iat` | 발급 시간 | 선택 |
| `roles` | 권한 정보 | 서버에서 직접 포함 |

📌 JWT에 **민감한 정보는 포함 금지**
> 주민번호, 비밀번호, 계좌번호 등 ❌  
> → 누구든 디코딩할 수 있음(암호화 X, 서명만 되어 있음)

---

## 4️⃣ 액세스 토큰 & 리프레시 토큰

| 구분 | Access Token | Refresh Token |
|------|--------------|----------------|
| 만료 | 짧게(5~30 min) | 길게(2주~1달) |
| 저장위치 | 메모리, Secure Cookie | httpOnly Cookie, DB |
| 역할 | 인증 매 요청 확인 | Access Token 재발급 |
| 탈취 시 위험 | 높음 | 상대적으로 낮음 |

📌 Refresh Token은 DB 또는 Redis에 관리 → 탈취 후 무효화 가능

---

## 5️⃣ JWT 인증 흐름 (Spring Security)

### ✔ 1. 로그인 (ID/PW 검증)

```
POST /user/login
 → JWT Access Token + Refresh Token 발급
```

### ✔ 2. 인증 필요한 요청

```
Authorization: Bearer <ACCESS_TOKEN>
```

### ✔ 3. 필터에서 인증 처리 흐름

| 컴포넌트 | 역할 |
|-------|-----|
| `JwtAuthenticationFilter` | 토큰 추출 및 검증 |
| `JwtTokenProvider` | 토큰 생성/해석 |
| `SecurityContext` | 인증 결과 저장 |
| `AuthenticationEntryPoint` | 인증 실패 401 응답 |
| `AccessDeniedHandler` | 권한 부족 403 응답 |

---

## 6️⃣ JWT 장단점 정리

| 장점 | 단점 |
|------|------|
| 서버 확장성 👍 | 토큰 탈취 시 악용 가능 |
| 인증 상태 공유 쉬움 | 토큰 무효화 어려움 |
| 요청마다 DB조회 최소화 | Payload 디코딩 가능 → 민감정보 X |

📌 보안 베스트 프랙티스

- HTTPS 필수
- Access Token 짧게
- Refresh Token httpOnly 쿠키 저장
- 로그아웃 시 **Refresh Token 제거 + Blacklist 처리**

---

## 7️⃣ Spring Security 설정 요약

```java
.addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider),
                 UsernamePasswordAuthenticationFilter.class);
```
→ 로그인 필터 전에 JWT 필터 실행

```java
.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
```
→ 세션 인증 X

---

## 8️⃣ JWT vs Session 기반 인증

| 구분 | Session | JWT |
|------|--------|-----|
| 인증 정보 저장 | 서버 세션 저장소 | 토큰 내 저장 |
| 서버 상태 | Stateful | Stateless |
| 확장성 | 낮음 | 높음 |
| 무효화 | 쉽게 가능 | 어려움 |
| 네트워크 | 내부 환경에 강함 | 클라우드 & API 에 딱! |

> 현대 MSA 환경에서는 **JWT + OAuth2** 조합이 가장 널리 쓰임

---

## 9️⃣ JWT 흐름 요약 그림

```
[로그인 요청] → [서버 인증] → JWT 발급 → [클라이언트 저장]

요청 → JWT 포함 → 서버에서 검증 → Controller 실행
  │
  ├─ 토큰 없음/유효 X → 401 AuthenticationEntryPoint
  └─ 권한 부족 → 403 AccessDeniedHandler
```

---

## 🔥 핵심 키워드 정리

- JWT → Stateless 인증 방식
- Signature로 위변조 방지(✓) / 암호화(X)
- Access · Refresh Token 전략
- Spring Security 필터 기반 인증 구조

---

