import "./assets/css/styles.css";
import "./assets/css/guest.css";


function App() {
  return (
    <>
      {/* Header.js start  */}
      <div id="header">
        <h1>
          <a href="#/">방명록 REACT</a>
        </h1>
      </div>
      {/* Header.js end  */}

      {/* Navigation.js start  */}
      <div id="navigation">
        <p>
          <strong>메 뉴</strong>
        </p>
        <ul className="guest_menus">
          <li>
            <a id="menu_guest_home" href="#guest_home">
              방명록홈
            </a>
          </li>
          <li>
            <a id="menu_guest_list" href="#guest_list">
              방명록리스트
            </a>
          </li>
          <li>
            <a id="menu_guest_write_form" href="#guest_write_form">
              방명록쓰기폼
            </a>
          </li>
          <li>
            <a href="http://localhost/swagger-ui/index.html">Swagger</a>
          </li>
        </ul>
      </div>
      {/* Navigation.js end  */}

      <div id="wrapper">
        <div id="content">
          {/* GuestContent.js start  */}
          {/*  <img
            src="./image/enter.png"
            style={{ margin: 10, width: 540, height: 350 }}
            alt=""
          /> */}
         
          {/* GuestContent.js end  */}
        </div>
      </div>
      {/* Footer.js start  */}
      <div id="footer">
        <p align="center">
          Copyright (©) By Kimkyoungho.[김경호] All rights reserved.
        </p>
      </div>
      {/* Footer.js end  */}
    </>
  );
}
export default App;
