React 앱 생성 순서(WebPack CRA)

1. Node.js 설치 확인
   React 앱을 만들기 위해서는 Node.js가 설치되어 있어야 합니다.

```bash
node -v
npm -v
```


> 없다면, https://nodejs.org/ 에서 최신 LTS 버전을 설치하세요.

- 스크립트보안오류발생시 PSSecurityException해결방법
  파워쉘 관리자 권한으로 실행 후

```bash
PS C:\Users\itwill> Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
``` 

 > Y 입력후엔터


 
 
2. 터미널 또는 명령 프롬프트 열기

 PS C:\Users\itwill> cd C:\2025-07-JAVA-DEVELOPER\workspace-code

 PS C:\2025-07-JAVA-DEVELOPER\workspace-code>

3. React 앱 생성 명령 실행

```bash
npx create-react-app react-start-cra
```

- react-start-cra 은 생성할 프로젝트 폴더 이름입니다. 원하는 이름으로 변경 가능.
- npx는 최신 버전의 create-react-app을 실행합니다.

4. 프로젝트 폴더로 이동

```bash
 cd react-start-cra
```

5. vscode 실행

```bash
 code .
```

6. vscode 보기메뉴에서 터미널실행

```bash
PS C:\2025-07-JAVA-DEVELOPER\workspace-code\react-start-cra>
```

7. 개발 서버 실행

```bash
  npm start
```

- 기본 웹 브라우저에서 http://localhost:3000이 자동으로 열리며 앱이 실행됩니다.

8. 빌드 (배포용 코드 생성)

```bash
    npm run build
```
| 작업       | 설명                                           |
| -------- | -------------------------------------------- |
| 코드 번들링   | 여러 JS 파일을 하나로 압축 (예: Webpack, Vite 등)        |
| 트랜스파일링   | 최신 JS(ES6+) → 구형 브라우저 호환 JS (Babel 등)        |
| 이미지 최적화  | PNG, JPG, SVG 압축                             |
| CSS 최적화  | CSS 병합, 미니파이                                 |
| 환경 변수 처리 | `.env.production` 같은 파일에서 `REACT_APP_` 변수 사용 |



- 최적화된 정적 파일을 build 폴더에 생성

9. 패키지 설치 / 삭제(package.json이 있는 폴더에서실행)

```bash
  npm install axios
  npm uninstall axios

  npm install
```

- npm install axios : axios설치
  > axios 라이브러리를 현재 Node.js 또는 React 프로젝트에 설치하는 명령어입니다.
- npm uninstall axios : axios삭제
  > axios 라이브러리를 현재 Node.js 또는 React 프로젝트에서 삭제하는 명령어입니다.
- npm install
  > 명령어는 Node.js 패키지 관리자인 npm을 사용하여 프로젝트에 필요한 패키지(라이브러리 또는 모듈)를 설치하는 명령어입니다. 프로젝트 폴더 내의 package.json 파일에 명시된 의존성(dependencies)을 기준으로, 필요한 패키지들을 다운로드하여 설치하고, 관련 정보를 package.json 파일에 업데이트합니다.
