# React useContext 사용 순서 정리

## 1️⃣ 초기값이 [] 인 Context객체생성후 App.jsx 에서 export

App.jsx

```javascript

export const UserGlobalCommonContext = React.createContext([]);
function App(){
  ...
}
```

## 2️⃣ 2. App.jsx 컴포넌트에서 Provider로 공급할값 상태유지하기

App.jsx

```javascript
export default function App() {

  const [loginStatus, setLoginStatus] = useState({
    isLogin:false,
    loginUser:{}
  });

  return (
    <>
      ...
    </>
  );
}
export default App;
```

## 2️⃣ 2. App.jsx 모든컴포넌트에 Provider로 값 공급하기 [Context객체.Provider태그]

App.jsx

```javascript

export default function App() {
  const [loginStatus, setLoginStatus] = useState({
    isLogin:false,
    loginUser:{}
  });

  return (
    <UserGlobalCommonContext.Provider value={[loginStatus, setLoginStatus]}>
      <Header />
       .....
      <Footer/>
    </UserGlobalCommonContext.Provider>
  );
}
export default App;
```

## 3️⃣ 하위 컴포넌트에서 useContext로 사용하기

Navigation.jsx

```javascript
import { UserGlobalCommonContext } from "../App";

export default function Navigation() {
  const [loginStatus, setLoginStatus] = useContext(UserGlobalCommonContext);

  return (
    <div id="navigation">
      <p>
        <strong>메뉴</strong>
      </p>
      <ul>
        {!loginStatus.isLogin ? (
          <li>
            <Link to={"/user_login_form"}>로그인</Link>
          </li>
        ) : (
          <li>
            <Link to={""} onClick={userLogoutAction}>
              로그아웃
            </Link>
          </li>
        )}
      </ul>
    </div>
  );
}
```

---

## 🔍 정리

| 단계 | 설명                                            |
| ---- | ----------------------------------------------- |
| 1    | createContext로 Context 객체 생성               |
| 2    | Provider로 데이터 공급(최상위 또는 필요한 범위) |
| 3    | useContext Hook으로 데이터 사용                 |

---

### 📌 Tip

- Context는 **전역 상태 공유에 유용**
- 남발 시 컴포넌트 재렌더링 증가 → 성능 저하 발생 가능
- 글로벌 상태 관리가 많다면 Recoil, Zustand, Redux 등 고려

---

Made by ChatGPT 😊
