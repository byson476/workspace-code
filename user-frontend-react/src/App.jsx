import "./assets/css/styles.css";
import "./assets/css/user.css";
import * as userApi from "./api/userApi";
function App() {
  userApi.userLoginCheck()
  return (
    <>
     
   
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
     
    </>
  );
}
export default App;
