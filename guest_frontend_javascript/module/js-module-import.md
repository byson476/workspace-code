# JavaScript 모듈 Import 종류 정리

## 1. 기본(Default) Import  
```js
import something from './module.js';
```

## 2. 이름(명시적) Import — Named Import  
```js
import { a, b } from './module.js';
```

## 3. 별칭 Import — Aliased Import  
```js
import { a as alpha, b as beta } from './module.js';
```

## 4. 전체 모듈 Import — Namespace Import  
```js
import * as utils from './utils.js';
utils.func();
```

## 5. 혼합 Import — Default + Named  
```js
import defaultThing, { a, b } from './module.js';
```

## 6. 모듈 실행 목적 Import (Side-effect Import)  
```js
import './setup.js';
```

## 7. 동적 Import (Dynamic Import)  
```js
const module = await import('./module.js');
```

# ES Modules vs CommonJS 차이

| 구분 | ES Module (ESM) | CommonJS (CJS) |
|------|------------------|----------------|
| import 문법 | `import` | `require()` |
| export 문법 | `export` | `module.exports` |
| 환경 | 브라우저, Node | Node.js 중심 |
| 로딩 방식 | 정적 분석(compile time) | 런타임 |
| 대표 코드 | `import x from...` | `const x = require(...)` |

# script type="module" vs 일반 script 차이

## ① ES Module 방식  
```html
<script type="module" src="./index.js"></script>
```

## ② 일반 스크립트  
```html
<script src="./index.js"></script>
```
