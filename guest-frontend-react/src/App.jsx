import "./assets/css/styles.css";
import "./assets/css/guest.css";
import Header from "./layout/Header";
import Navigation from "./layout/Navigation";
import Footer from "./layout/Footer";
import { Route, Routes } from "react-router-dom";
import { GuestMain } from "./page/GuestMain";
import { GuestWriteForm } from "./page/GuestWriteForm";
import { GuestView } from "./page/GuestView";
import { GuestList } from "./page/GuestList";
import { GuestModifyForm } from "./page/GuestModifyForm";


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
            <Route path="/" exact element={<GuestMain/>}/>
            <Route path="guest_main" element={<GuestMain/>}/>
            <Route path="guest_list" element={<GuestList/>}/>
            <Route path="guest_view/:guestNo" element={<GuestView/>}/>
            <Route path="guest_write_form" element={<GuestWriteForm/>}/>
            <Route path="guest_modify_form/:guestNo" element={<GuestModifyForm/>}/>
         </Routes>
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
