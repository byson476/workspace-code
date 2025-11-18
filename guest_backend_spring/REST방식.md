# REST 방식 

---

## 📌 1. 강의 목표
- REST의 개념과 핵심 원리를 이해한다.
- RESTful API 설계 규칙을 실제 예제로 이해한다.
<<<<<<< HEAD:guest_backend_spring/REST방식.md
=======

>>>>>>> a28cb826f52ca2dc0a11e84d011ecb2b2f11eff8:guest_backend_spring/src/main/resources/REST방식.md

---

## ❗ 2. REST란 무엇인가?
REST(Representational State Transfer)는 **웹 기반 아키텍처 스타일**로, 클라이언트와 서버가 데이터를 주고받는 규칙을 정의한 방식이다.

👉 REST는 "기술"이 아니라 **설계 철학(Principle)**
👉 HTTP 기반에서 가장 많이 사용되는 구조

---

## 🧩 3. REST의 핵심 개념 (3요소)
### ✔ 1) 자원(Resource)
- URI로 표현
- 예: `/users`, `/posts/1`, `/products/3`

### ✔ 2) 행위(Verb)
- HTTP 메서드로 표현
- GET, POST, PUT, PATCH, DELETE

### ✔ 3) 표현(Representation)
- JSON(대부분), XML 등

---

## 🏗 4. REST의 6가지 제약 조건
1. **클라이언트-서버 구조**
2. **무상태성(Stateless)**
3. **캐시 가능(Cacheable)**
4. **계층 구조(Layered System)**
5. **인터페이스 일관성(Uniform Interface)**
6. **코드 온 디맨드(Optional)**

이 제약을 지킬수록 **RESTful**해진다.

---

## 📚 5. HTTP 메서드 정리
| 메서드 | 역할 | 특징 |
|--------|-------|---------|
| GET | 조회 | 멱등 |
| POST | 생성 | 멱등 아님 |
| PUT | 전체 업데이트 | 멱등 |
| PATCH | 부분 업데이트 | 멱등 아님 |
| DELETE | 삭제 | 멱등 |

**멱등(idempotent)** = 같은 요청을 여러 번 해도 결과가 같다.

---

## 🛠 6. RESTful API 설계 규칙
### ✔ 명사 기반 URI 사용 (동사 ❌)
```
GET /getUsers   (X)
GET /users      (O)
```

### ✔ 복수형 사용
```
/users
/orders
```

### ✔ 계층 구조 표현
```
/users/1/orders
/posts/10/comments
```

### ✔ 슬래시(/)로 자원 구분, 하이픈(-) 사용
```
/user-profile   (O)
/user_profile   (X)
```

---

## 💡 7. REST 예제: 게시글(Post) 관리 API
### 1) 게시글 목록 조회
```
GET /posts
```
**응답 예시**
```json
[
  { "id": 1, "title": "첫 글" },
  { "id": 2, "title": "두 번째 글" }
]
```

### 2) 게시글 상세 조회
```
GET /posts/1
```

### 3) 게시글 생성
```
POST /posts
```
**요청 예시**
```json
{
  "title": "새 글",
  "content": "내용입니다"
}
```

### 4) 게시글 전체 수정
```
PUT /posts/1
```

### 5) 게시글 부분 수정
```
PATCH /posts/1
```

### 6) 게시글 삭제
```
DELETE /posts/1
```

---

## 🔍 8. REST API 응답 예시
### ✔ 성공 예시
```json
{
  "status": "success",
  "data": {
    "id": 1,
    "title": "첫 글"
  }
}
```

### ✔ 에러 예시
```json
{
  "status": "error",
  "message": "Post not found",
  "code": 404
}
```

---

## ⚔ 9. REST vs SOAP 비교
| 구분 | REST | SOAP |
|------|------|------|
| 방식 | 아키텍처 스타일 | 프로토콜 |
| 데이터 | JSON | XML |
| 속도 | 빠름 | 느림 |
| 사용성 | 쉽고 단순 | 복잡 |
| 활용 | 웹·모바일 대부분 | 금융·보안·레거시 |

---

## 🧪 10. REST API 테스트 도구
- Postman
- Insomnia
- Swagger UI
- curl


---

## 📝 11. 5줄 요약
- REST는 HTTP 기반의 아키텍처 스타일이다.
- 자원은 URI로, 동작은 HTTP 메서드로 표현한다.
- RESTful API는 일관성 있는 표준 규칙을 따른 API이다.
- 대부분의 웹/모바일 서비스가 REST 기반으로 구성된다.
- 면접에서 매우 자주 등장하므로 반드시 이해해야 한다.

---

## END

