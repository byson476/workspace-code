import "./assets/css/styles.css";
import "./assets/css/user.css";
import * as userApi from "./api/userApi";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer"
import { Route, Routes } from "react-router-dom";
import {UserMainPage} from "./page/UserMainPage"
import {UserWriteFormPage} from "./page/UserWriteFormPage"
import {UserLoginFormPage} from "./page/UserLoginFormPage"
import React from "react";
/***초기값이{} 인 Context객체생성후  export */
export const UserGlobalCommonContext = React.createContext({});
function App() {
  userApi.userLoginCheck()
  return (
    <>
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
            <Route path="/" element={<UserMainPage/>}/>
            <Route path="/user_main" element={<UserMainPage/>}/>
            <Route path="/user_write_form" element={<UserWriteFormPage/>}/>
            <Route path="/user_login_form" element={<UserLoginFormPage/>}/>
          </Routes>
          {/* UserContent.jsx end */}
        </div>
      </div>
      {/* Footer.jsx start */}
      <Footer />
      {/* Footer.jsx end */}
    </>
  );
}
export default App;
