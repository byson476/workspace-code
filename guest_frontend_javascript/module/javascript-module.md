# JavaScript 모듈(Module) 이해하기

## 1. 모듈이란?
**모듈(Module)** 은 코드를 기능별로 분리해 하나의 파일처럼 관리하는 시스템이다.  
각 파일은 독립적인 스코프를 가지며, 필요한 기능을 다른 파일로 내보내거나(import/export) 가져올 수 있다.

---

## 2. 모듈을 사용하는 이유

### ✔ 유지보수하기 쉬움
기능을 파일 단위로 나누어 수정·확장하기 좋다.

### ✔ 재사용성 증가
한번 만든 함수·클래스를 여러 파일에서 재사용할 수 있다.

### ✔ 전역 변수 충돌 방지
각 모듈은 자체 스코프를 가지므로 변수 충돌 위험이 줄어든다.

### ✔ 협업에 적합
여러 개발자가 파일 단위로 역할을 나누어 작업할 수 있어 생산성이 올라간다.

---

## 3. ES6 모듈 기본 문법

### 📤 1) 내보내기 (export)

#### (1) 개별 export
```javascript
export const PI = 3.14;

export function add(a, b) {
  return a + b;
}
```

#### (2) 묶어서 export
```javascript
function minus(a, b) {
  return a - b;
}

function multiply(a, b) {
  return a * b;
}

export { minus, multiply };
```

#### (3) 기본 export (default)
```javascript
export default function sayHello() {
  console.log("Hello!");
}
```

---

### 📥 2) 가져오기 (import)

#### (1) 개별 import
```javascript
import { PI, add } from "./math.js";
```

#### (2) default import
```javascript
import sayHello from "./hello.js";

sayHello();
```

#### (3) 전체 모듈 가져오기
```javascript
import * as math from "./math.js";

console.log(math.PI);
console.log(math.add(1, 2));
```

---

## 4. 모듈 사용 시 주의사항

### ✔ HTML에서 사용 시 `<script>`에 type="module" 지정
```html
<script type="module" src="app.js"></script>
```

### ✔ import 경로에 확장자 `.js` 명시
```javascript
import { add } from "./math.js";
```

### ✔ 모듈은 자동으로 지연 로딩(defer)됨
script 태그의 순서와 무관하게 실행이 관리된다.

---

## 5. Node.js의 CommonJS 방식과 비교

| 구분 | ES Module | CommonJS |
|------|-----------|----------|
| 사용 환경 | 브라우저 / Node.js | Node.js |
| 내보내기 | export | module.exports |
| 가져오기 | import | require |
| 로딩 방식 | 비동기 | 동기 |
| 표준 여부 | ES6 공식 표준 | Node 전용 방식 |

---

## 6. 예시 프로젝트 구조

```
project/
 ├── math.js
 └── app.js
```

### math.js
```javascript
export function add(a, b) {
  return a + b;
}

export const PI = 3.14;
```

### app.js
```javascript
import { add, PI } from "./math.js";

console.log(add(2, 3));  // 5
console.log(PI);         // 3.14
```

---

## 7. 요약
- 모듈은 코드의 구조화를 위해 사용한다.  
- `export / import` 문법으로 기능을 공유한다.  
- 유지보수성과 재사용성이 뛰어나 협업에 특히 유리하다.  
- 브라우저는 ES Modules, Node.js는 CommonJS 방식이 기본이다.

---
