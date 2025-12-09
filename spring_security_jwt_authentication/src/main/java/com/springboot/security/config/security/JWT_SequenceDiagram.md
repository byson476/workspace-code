# 🔄 JWT 인증 요청 – 응답 시나리오 (Sequence Diagram)

JWT 기반 인증이 실제 요청에서 어떻게 동작하는지 **시퀀스 다이어그램** 형태로 정리한 강의 자료입니다.

---

## 1️⃣ 로그인 과정 (Access + Refresh Token 발급)

```mermaid
sequenceDiagram
    autonumber
    participant C as Client (브라우저/앱)
    participant S as Server (Spring Security)
    participant U as UserDetailsService
    participant T as JwtTokenProvider

    C->>S: POST /user/login (ID/PW)
    S->>U: 사용자 검증 (DB 조회)
    U-->>S: 사용자 정보 반환
    S->>T: Access/Refresh Token 생성 요청
    T-->>S: JWT Access Token + Refresh Token 반환
    S-->>C: 로그인 성공 응답 (토큰 전달)
```

📌 결과  
- 클라이언트는 **JWT Access / Refresh Token 저장**
- 이후 요청부터 Access Token으로 인증 시도

---

## 2️⃣ 인증이 필요한 API 요청 과정

```mermaid
sequenceDiagram
    autonumber
    participant C as Client
    participant S as Security FilterChain
    participant F as JwtAuthenticationFilter
    participant T as JwtTokenProvider
    participant Ctx as SecurityContext
    participant API as Controller

    C->>S: Authorization: Bearer AccessToken
    S->>F: JWT 필터 실행
    F->>T: 토큰 유효성 검사
    T-->>F: Claims(사용자 ID, 권한) 반환
    F->>Ctx: 인증 정보 저장(Authentication 객체)
    S->>API: 인가 처리 후 컨트롤러 실행
    API-->>C: 요청 처리 결과 응답
```

📌 결과  
- SecurityContextHolder 에 인증 정보가 담긴 `Authentication` 저장

---

## 3️⃣ Refresh Token을 통한 Access Token 재발급

```mermaid
sequenceDiagram
    autonumber
    participant C as Client
    participant S as Server
    participant T as JwtTokenProvider

    C->>S: POST /user/refresh (Refresh Token 포함)
    S->>T: Refresh Token 검증
    T-->>S: 유효할 경우 새로운 Access Token 생성
    S-->>C: 새 Access Token 반환
```

✔ Refresh Token은 보통  
- **HttpOnly 쿠키** 또는  
- **서버 DB / Redis**에서 관리

---

## 4️⃣ 오류 처리 흐름

```mermaid
flowchart LR
    A[요청 도착] --> B{JWT 존재?}
    B -->|No| C[401 Unauthorized <br/> AuthenticationEntryPoint]
    B -->|Yes| D{JWT 유효?}
    D -->|No| C
    D -->|Yes| E{권한 부족?}
    E -->|Yes| F[403 Forbidden <br/> AccessDeniedHandler]
    E -->|No| G[Controller 실행]
```

📌 정리  
| 상황 | 응답 | 처리 컴포넌트 |
|------|------|--------------|
| 인증 정보 없음 | 401 | AuthenticationEntryPoint |
| 인증 되었지만 권한 부족 | 403 | AccessDeniedHandler |

---

## 🏁 핵심 요약

| 요소 | 역할 |
|------|------|
| Access Token | 매 요청 인증 |
| Refresh Token | Access Token 재발급 |
| JwtAuthenticationFilter | 토큰 파싱 & 인증 처리 |
| SecurityContext | 인증 상태 저장 |
| EntryPoint / DeniedHandler | 오류 응답 구분 (401 / 403) |

---

