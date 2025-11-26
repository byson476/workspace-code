# Vite + React 프로젝트 생성 방법 


---

## 1. 사전 준비

### 1-1. Node.js 설치 확인

Vite는 Node.js 위에서 동작하므로 먼저 Node.js가 설치되어 있어야 합니다.

1. 터미널(또는 PowerShell, CMD)을 열고 아래 명령을 실행합니다.

   ```bash
   node -v
   npm -v
   ```

2. 버전이 숫자로 나오면 설치 완료입니다.  
3. 설치가 안 되어 있다면 Node.js 공식 사이트에서 LTS 버전을 설치합니다.

- Node.js 공식 사이트:  
  - 구글 검색어: `nodejs download`
  - LTS 버전 권장 (예: 20.x LTS)

---

## 2. Vite란 무엇인가?

- **Vite**는 차세대 프론트엔드 빌드 도구입니다.
- 기존 `Create React App`보다 **속도가 훨씬 빠른 개발 서버**를 제공합니다.
- ES Modules 기반으로 개발 서버를 구성하여, 수정 시 **핫 리로드가 매우 빠름**.
- React, Vue, Svelte 등 여러 프레임워크 템플릿을 지원.



---

## 3. React란 무엇인가? 

- **React**는 Facebook(현재 Meta)에서 만든 **UI 라이브러리**입니다.
- “컴포넌트” 단위로 화면을 쪼개서 개발합니다.
- Vite는 React 프로젝트를 빠르게 시작할 수 있게 **환경만 세팅**해 주는 역할입니다.

---

## 4. Vite + React 프로젝트 생성하기

이제 실제로 Vite를 사용해서 React 프로젝트를 만들어 봅니다.

### 4-1. 작업 폴더

1. C:\2025-07-JAVA-DEVELOPER\workspace-code

### 4-2. 터미널 열기

```bash
 PS C:\2025-07-JAVA-DEVELOPER\workspace-code>
```
---

## 5. `npm create vite@latest react-start-vite` 명령으로 생성

### 5-1. 기본 명령

터미널에 아래 명령을 입력합니다.

```bash
npm create vite@latest react-start-vite
```

### 5-2. 인터랙티브 질문 흐름

명령을 실행하면 아래와 같이 질문이 나옵니다.


1. **Select a framework:**  
   - 화살표 키로 이동하여 **React** 선택 후 Enter

2. **Select a variant:** (React 템플릿 종류)
   - 대표적인 선택지:
     - `JavaScript` / `JavaScript + SWC`
     - `TypeScript` / `TypeScript + SWC`
   - 초보자: `JavaScript` 또는 `JavaScript + SWC`
   - 타입 안정성을 원하면: `TypeScript` 또는 `TypeScript + SWC`

> **SWC란?**  
> - Rust로 작성된 빠른 컴파일러.  
> - Babel보다 빌드 속도가 빠른 편이라 Vite + React에서 자주 사용.

선택을 모두 마치면, `cd 프로젝트이름` 등의 안내 문구가 출력됩니다.

---

## 6. 프로젝트 폴더로 이동 후 패키지 설치

### 6-1. 프로젝트 폴더 이동

```bash
cd 프로젝트이름
# 예시
cd react-start-vite
```

### 6-2. 패키지 설치 (`npm install`)

Vite 프로젝트에는 `package.json`에있는 라이브러리가 이미설치된 상태입니다.  
`npm install` 을 실행하지않아도 됩니다.

```bash
npm install
```

---
## 7. vscode실행후 터미널실행

### 7-1. vscode실행 (`code .`)
```bash
code .
```

### 7-2. vscode 보기메뉴에서 터미널실행

```bash
PS C:\2025-07-JAVA-DEVELOPER\workspace-code\react-start-vite>
```

### 7-3. 개발 서버 실행 (`npm run dev`)

개발 서버를 실행합니다.

```bash
npm run dev
```


성공하면 대략 이런 메시지가 뜹니다.

```bash
  VITE vX.X.X  ready in XXX ms

  ➜  Local:   http://localhost:5173/
  ➜  Network: http://192.168.xx.xx:5173/
```

브라우저에서 `http://localhost:5173`으로 접속하면  
기본 Vite + React 화면이 보입니다.

> **Tip**: VS Code에서는 `Ctrl + 클릭`으로 주소를 바로 열 수 있습니다.

---

### 7-4. 배포파일 생성 (`npm run build`)
 
 기본적으로 dist 디렉터리에 빌드 결과물이 저장되며, <br>
 배포 시 dist 디렉터리를 원하는 플랫폼에 맞춰 그대로 배포하면 됩니다.


```bash
npm run build
```
### 7-5. 로컬에서 앱 테스트하기(`npm run preview`)

```bash
npm run preview
```
vite preview 명령을 실행하게 되면 정적 웹 서버가 실행되며, <br>
이 서버는 dist 내에 존재하는 파일을 http://localhost:4173 경로를 통해 배포합니다. <br>
브라우저를 통해 사이트에 접속하여 실제 배포 시 어떻게 보여질 것인지 쉽게 파악할 수 있습니다.<br>
만약 특정 포트를 지정하고자 한다면 --port 옵션을 이용해주세요.

## 8. 프로젝트 구조 간단 설명

생성된 폴더 구조(대략):

```text
my-react-app/
├─ node_modules/        # 설치된 라이브러리들 (자동 생성)
├─ public/              # 정적 파일 폴더 (이미지 등)
├─ src/                 # 실제 React 코드가 들어가는 폴더
│  ├─ assets/
│  ├─ App.jsx (또는 App.tsx)
│  ├─ main.jsx (또는 main.tsx)
├─ index.html
├─ package.json
├─ vite.config.js (또는 vite.config.ts)
└─ ...
```

### 8-1. `src/main.jsx`

- React 앱이 **시작되는 entry 파일**입니다.
- `ReactDOM.createRoot()`로 `index.html`의 `#root`에 React 앱을 붙입니다.

예시:

```jsx
import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App.jsx'
import './index.css'

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>,
)
```

### 8-2. `src/App.jsx`

- 실제로 화면에 보이는 **최상위 컴포넌트**입니다.
- 여기서부터 컴포넌트를 나누고, 페이지를 구성해 나갑니다.

### 8-3. `index.html`

- 일반 HTML 파일이지만, `<div id="root"></div>` 부분이 중요합니다.
- React가 이 `root`에 렌더링됩니다.

### 8-4. `vite.config.js`

- Vite 설정 파일입니다.
- 별도 설정이 필요 없으면 건드리지 않아도 됩니다.
- 나중에 별칭(alias), 프록시(proxy) 등을 설정할 때 수정합니다.

---

## 9. 자주 사용하는 명령어 정리

```bash
# 개발 서버 실행
npm run dev

# 빌드 (배포용 번들 생성)
npm run build

# 빌드된 결과물 미리보기
npm run preview
```

- `npm run build` 실행 후 `dist/` 폴더가 생기며, 이 폴더 내용을 서버에 올려서 배포합니다.
- `npm run preview`는 로컬에서 **배포 버전**이 잘 동작하는지 확인할 때 사용합니다.

---

## 10. 자주 발생하는 오류 & 해결법

### 10-1. `npm: command not found` / `'npm'은(는) 내부 또는 외부 명령...`

- Node.js 설치 여부 확인
- 설치 후 **새 터미널을 열어서** 다시 실행해 보기
- 환경 변수 PATH 문제가 있는지 확인 (일반적으로 설치 시 자동 설정됨)

### 10-2. 포트 충돌 (예: 5173 포트 사용 중)

- 다른 Vite dev 서버가 이미 실행 중일 수 있음
  - 기존 터미널에서 `Ctrl + C`로 종료 후 다시 실행
- 또는 자동으로 다른 포트를 사용하도록 메시지가 뜨기도 함

### 10-3. `npm install`이 너무 느리거나 실패

- 네트워크 문제일 수 있음 → 잠시 후 다시 시도
- 회사/학원 네트워크의 프록시 문제일 수도 있음 → 관리자에게 확인

---

## 11. TypeScript 템플릿으로 생성하기 (선택)

TypeScript를 사용하고 싶다면 프로젝트 생성 단계에서 다음을 선택합니다.

1. **Select a framework:** `React`
2. **Select a variant:** `TypeScript` 또는 `TypeScript + SWC`

나머지 과정은 JavaScript 템플릿과 동일합니다.

---

## 12. 강의 진행 팁

1. **전체 흐름 먼저 보여주기**
   - 명령만 순서대로 빠르게 한번 보여준 후,
   - 다시 천천히 하나씩 설명하며 따라오게 하는 방식 추천.

2. **명령어를 크게 띄워 놓기**
   - PPT 또는 VS Code의 내장 터미널을 크게 보여주면서  
     `npm create vite@latest`, `npm install`, `npm run dev`  
     3단계를 계속 반복해서 강조합니다.

3. **완성 화면까지 확인**
   - 마지막에 브라우저 화면 `Vite + React` 로고가 뜨면  
     “여기까지 나오면 성공입니다!”라고 마무리.

---

## 13. 요약

- Vite는 **빠르고 간단한** 프론트엔드 빌드 도구이다.
- `npm create vite@latest` → React + 템플릿 선택 → `npm install` → `npm run dev` 순서로 진행한다.
- 생성된 프로젝트는 `src/main.jsx`, `src/App.jsx`, `index.html`이 핵심 파일이다.
- 개발이 끝나면 `npm run build`로 배포용 파일을 만든다.

이 문서를 그대로 강의에 활용하시면,  
수강생들이 **“Vite + React 프로젝트를 직접 만들어 본다”**는 경험을 할 수 있습니다.