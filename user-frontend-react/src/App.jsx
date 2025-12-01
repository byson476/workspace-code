import "./assets/css/styles.css";
import "./assets/css/user.css";
import * as userApi from "./api/userApi";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer"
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
          <img
            src="image/enter.png"
            alt="메인이미지"
            width="540"
            height="350px"
            style={{ margin: "10px" }}
          />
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
