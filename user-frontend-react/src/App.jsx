import "./assets/css/styles.css";
import "./assets/css/user.css";
import * as userApi from "./api/userApi";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer"
import { Route, Routes } from "react-router-dom";
import { UserMainPage } from "./page/UserMainPage"
import { UserWriteFormPage } from "./page/UserWriteFormPage"
import { UserLoginFormPage } from "./page/UserLoginFormPage"
import { UserViewPage } from "./page/UserViewPage"
import { UserNonPage } from "./page/UserNonePage"
import { UserModifyFormPage } from "./page/UserModifyFormPage"
import React, { useEffect, useState } from "react";
import * as responseStatusCode from "./api/responseStatusCode" ;
/***1.초기값이[] 인 Context객체생성후  export */
export const UserGlobalCommonContext = React.createContext([]);
function App() {
  const [loginStatus,setLoginStatus]=useState({
    isLogin:false,
    loginUser:{}
  }); 

  useEffect(()=>{
    (async()=>{
      const responseJsonObject=await userApi.userLoginCheck();
      console.log("userApi.userLoginCheck:"+responseJsonObject);
      setLoginStatus({
        isLogin:responseJsonObject.status===responseStatusCode.LOGIN_CHECK_SUCCESS_USER,
        loginUser:responseJsonObject.data
      });
    })();
  },[]);



  console.log("App.jsx update");
  console.log("App.jsx loginStatus",loginStatus);

  return (
    <>
      {/*
     2. Context객체.Provider태그로 App.jsx모든컴포넌트 포함시킴 
    */}
      <UserGlobalCommonContext.Provider value={[loginStatus,setLoginStatus]} >
        {/* Header.jsx start */}
        <Header />
        {/* Header.jsx end */}
        {/* Navigation.jsx start */}
        <Navigation />
        {/* Navigation.jsx end */}
        <div id="wrapper">
          <div id="content">
            {/* UserContent.jsx start */}
            <Routes>
              <Route path="/" element={<UserMainPage />} />
              <Route path="/user_main" element={<UserMainPage />} />
              <Route path="/user_write_form" element={<UserWriteFormPage />} />
              <Route path="/user_login_form" element={<UserLoginFormPage />} />
              <Route path="/user_view/:userId" element={(loginStatus.isLogin)?<UserViewPage/>:<UserMainPage/>} />
              <Route path="/user_modify_form/:userId" element={(loginStatus.isLogin)?<UserModifyFormPage/>:<UserMainPage/>} />
              <Route path="*" element={<UserNonPage/>}/>
            </Routes>
            {/* UserContent.jsx end */}
          </div>
        </div>
        {/* Footer.jsx start */}
        <Footer />
        {/* Footer.jsx end */}
      </UserGlobalCommonContext.Provider>
    </>
  );
}
export default App;
