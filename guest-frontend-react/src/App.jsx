import "./assets/css/styles.css";
import "./assets/css/guest.css";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer";


function App() {
  return (
    <>
      {/* Header.jsx start  */}
      <Header />
      {/* Header.jsx end  */}

      {/* Navigation.jsx start  */}
      <Navigation />
      {/* Navigation.jsx end  */}

      <div id="wrapper">
        <div id="content">
          {/* GuestContent.jsx start  */}
          {/*  <img
            src="./image/enter.png"
            style={{ margin: 10, width: 540, height: 350 }}
            alt=""
          /> */}

          {/* GuestContent.jsx end  */}
        </div>
      </div>
      {/* Footer.jsx start  */}
      <Footer />
      {/* Footer.jsx end  */}
    </>
  );
}
export default App;
