import { Route, Routes } from "react-router-dom";
import "./assets/css/styles.css";
import "./assets/css/user.css";
import Footer from "./layout/Footer";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import { UserMainPage } from "./page/UserMainPage";
import { UserWriteFormPage } from "./page/UserWriteFormPage";
import { UserLoginFormPage } from "./page/UserLoginFormPage";
import { UserViewPage } from "./page/UserViewPage";

import { UserModifyFormPage } from "./page/UserModifyFormPage";
import { UserNonPage } from "./page/UserNonePage";
import React, { useEffect, useState } from "react";


import { userLoginCheck } from "./util/loginCheck";
import KakaoRedirectPage from "./page/KakaoRedirectPage";


/********1.초기값이 {} 인 Context객체생성후 App.jsx 에서 export */
export const UserContext = React.createContext({});
function App() {
  const [loginStatus, setLoginStatus] = useState(
    {
      isLogin: false,
      loginUser: {}
    }
  );
  useEffect(() => {
    (async () => {
      const { isLogin, member } = userLoginCheck();
      console.log("userLoginCheck:", isLogin, member)
      setLoginStatus({
        isLogin: isLogin,
        loginUser: member
      });
    })();
  }, []);
  console.log(">>> App.jsx update")
  console.log(">>> App.jsx loginStatus:", loginStatus);
  return (
    <>
      {/*
     2. Context객체.Provider태그로 App.jsx모든컴포넌트 포함시킴 
    */}
      <UserContext.Provider value={{
        loginStatus,
        setLoginStatus
      }}>
        {/*Header.js start*/}
        <Header />
        {/*Header.js end*/}
        {/*Navigation.js start*/}
        <Navigation />

        {/*Navigation.js end*/}
        <div id="wrapper">
          <div id="content">
            {/*UserContent.js start*/}
            <Routes>
              <Route path="/" element={<UserMainPage />} />
              <Route path="/user_main" element={<UserMainPage />} />
              <Route path="/user_write_form"
                element={(!loginStatus.isLogin) ? <UserWriteFormPage /> : <UserMainPage />} />
              <Route path="/user_login_form"
                element={(!loginStatus.isLogin) ? <UserLoginFormPage /> : <UserMainPage />} />
           
              <Route path="/user_view/:userId"
                element={(loginStatus.isLogin) ? <UserViewPage /> : <UserMainPage />} />
              <Route path="/user_modify_form/:userId"
                element={(loginStatus.isLogin) ? <UserModifyFormPage /> : <UserMainPage />} />
              <Route path="/member/kakao" element={<KakaoRedirectPage />} />
            </Routes>
            {/*UserContent.js end*/}
          </div>
        </div>
        {/*Footer.js start*/}
        <Footer />
        {/*Footer.js end*/}
      </UserContext.Provider>
    </>
  );
}
export default App;
