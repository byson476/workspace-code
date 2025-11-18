# `<script type="module">` vs `<script>` 비교

## 1. 핵심 요약

| 항목 | `<script type="module">` | `<script>` |
|------|---------------------------|-------------|
| ES6 import/export 사용 | ✔ 가능 | ❌ 불가능 |
| 스코프 | 모듈 스코프(전역 오염 없음) | 전역 스코프 |
| 자동 defer | ✔ 자동 적용 | ❌ 적용 안 됨 |
| strict mode | 자동 적용 | 수동 설정 필요 |
| 중복 로드 시 캐싱 | ✔ 있음 | ❌ 없음 |
| 구형 브라우저 지원 | 일부 제한 | 넓은 범위 지원 |

---

## 2. `<script type="module">`

### ✔ import/export 문법 사용 가능
```javascript
import { add } from "./math.js";
```

### ✔ 파일이 독립적인 모듈 스코프를 가짐  
전역(window)에 변수가 노출되지 않음.

### ✔ 자동으로 defer 적용  
HTML 파싱이 끝난 후 실행됨.

### ✔ strict mode 자동 적용

---

## 3. 일반 `<script>`

### ✔ 전통적인 JS 실행 방식  
HTML 파싱 중 스크립트를 만나면 즉시 실행 → 파싱 일시 중단됨.

### ✔ import/export 지원 X  
```javascript
import { add } from "./math.js"; // ❌ 에러 발생
```

### ✔ 모든 변수가 전역(window)에 등록됨  
전역 변수 오염 위험이 있다.

---

## 4. 예시 비교

### 📌 모듈 버전
```html
<script type="module" src="./index.js"></script>
```

**index.js**
```javascript
import { add } from "./math.js";
console.log(add(2, 3));
```

---

### 📌 일반 스크립트 버전
```html
<script src="./index.js"></script>
```

**index.js**
```javascript
import { add } from "./math.js"; // ❌ SyntaxError
```

---

## 5. 어떤 것을 사용할까?

### ✔ 현대 JS 개발  
→ `<script type="module">` 권장  
(import/export, 스코프 보호, 캐싱 지원)

### ✔ 매우 단순한 레거시 코드  
→ `<script>`

---

## 6. 결론

> **`type="module"`은 현대 웹 개발에서 기본적으로 사용하는 방식이며 import/export와 모듈 스코프를 지원한다.**  
>  
> **일반 `<script>`는 전통적인 실행 방식이며 모듈 기능이 없다.**

---
