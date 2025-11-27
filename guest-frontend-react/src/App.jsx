import "./assets/css/styles.css";
import "./assets/css/guest.css";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer";
import { GuestMain } from "./component/GuestMain";
import { GuestView } from "./component/GuestView";
import { GuestList } from "./component/GuestList";
import { GuestWriteForm } from "./component/GuestWriteForm";
import { Route, Routes } from "react-router-dom";
import { GuestModifyForm } from "./component/GuestModifyForm";


function App() {
  return (
    <>
      {/* Header.js start  */}
      <Header />
      {/* Header.js end  */}

      {/* Navigation.js start  */}
      <Navigation />
      {/* Navigation.js end  */}

      <div id="wrapper">
        <div id="content">
          {/* GuestContent.js start  */}
          {
            /*********route path *********
            #guest_main
            #guest_list
            #guest_write_form
            #guest_view/1
            #guest_modify_form/1
           **************************/
          }
          <Routes>
            <Route path="/" exact element={<GuestMain />} />
            <Route path="guest_main" element={<GuestMain />} />
            <Route path="guest_list" element={<GuestList />} />
            <Route path="guest_write_form" element={<GuestWriteForm />} />
            <Route path="guest_view/:guestNo" element={<GuestView />} />
            <Route path="guest_modify_form/:guestNo" element={<GuestModifyForm />} />

          </Routes>


          {/* GuestContent.js end  */}
        </div>
      </div>
      {/* Footer.js start  */}
      <Footer />
      {/* Footer.js end  */}
    </>
  );
}
export default App;
