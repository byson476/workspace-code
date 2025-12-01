
# React useContext 사용 순서 정리

## 1️⃣ Context 생성하기
```javascript
import { createContext } from 'react';

export const ThemeContext = createContext(null);
```

## 2️⃣ Provider로 값 공급하기
```javascript
import React, { useState } from 'react';
import { ThemeContext } from './ThemeContext';

export default function App() {
  const [theme, setTheme] = useState("dark");

  return (
    <ThemeContext.Provider value={{ theme, setTheme }}>
      <Home />
    </ThemeContext.Provider>
  );
}
```

## 3️⃣ 하위 컴포넌트에서 useContext로 사용하기
```javascript
import React, { useContext } from 'react';
import { ThemeContext } from './ThemeContext';

export default function Home() {
  const { theme, setTheme } = useContext(ThemeContext);

  return (
    <div>
      <h2>Current Theme: {theme}</h2>
      <button onClick={() => setTheme(theme === "dark" ? "light" : "dark")}>
        Toggle Theme
      </button>
    </div>
  );
}
```

---

## 🔍 정리

| 단계 | 설명 |
|-----|-----|
| 1 | createContext로 Context 객체 생성 |
| 2 | Provider로 데이터 공급(최상위 또는 필요한 범위) |
| 3 | useContext Hook으로 데이터 사용 |

---

### 📌 Tip
- Context는 **전역 상태 공유에 유용**
- 남발 시 컴포넌트 재렌더링 증가 → 성능 저하 발생 가능
- 글로벌 상태 관리가 많다면 Recoil, Zustand, Redux 등 고려

---

Made by ChatGPT 😊
