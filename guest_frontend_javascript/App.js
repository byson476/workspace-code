import { GuestListPage } from "./page/GuestListPage.js";
import { GuestMainPage } from "./page/GuestMainPage.js";
import { GuestModifyFormPage } from "./page/GuestModifyFormPage.js";
import { GuestViewPage } from "./page/GuestViewPage.js";
import { GuestWriteFormPage } from "./page/GuestWriteFormPage.js";
const App = function () {
    /*
    
    #guest_main
    #guest_list
    #guest_view/1
    #guest_write_form
    #guest_modify_form/1
    
    */

    window.addEventListener('load', function () {
        let hash = this.window.location.hash;
        hash = (hash == null || hash == "" || hash == "#") ? '#guest_main' : hash;
        navigate(hash);
    });

    window.addEventListener('hashchange', function () {
        let hash = this.window.location.hash;
        hash = (hash == null || hash == "" || hash == "#") ? '#guest_main' : hash;
        navigate(hash);
    });
    window.addEventListener('click', function (e) {
        /*
        <input id="btn_guest_list_btn" type="button" value="방명록목록" data-navigate="#guest_list">
        if (e.target.getAttribute("data-navigate")) {
            console.log(e.target.getAttribute("data-navigate"));
        };
        */
        e.target.dataset.navigate ? (window.location.hash = e.target.dataset.navigate) : "";
    });
    const navigate = function (hash) {
        if (hash == '#guest_main') {
            GuestMainPage();
        } else if (hash == '#guest_list') {
            GuestListPage();
        } else if (hash == '#guest_write_form') {
            GuestWriteFormPage();
        } else if (hash.startsWith('#guest_view')) {
            /*
            #guest_view/1
            #guest_view/12
            */
            let guestNo = hash.substring(hash.lastIndexOf("/") + 1);
            GuestViewPage(guestNo);
        } else if (hash.startsWith("#guest_modify_form")) {
            /*
           #guest_modify_form/1
           #guest_modify_form/12
           */
            let guestNo = hash.substring(hash.lastIndexOf("/") + 1);
            GuestModifyFormPage(guestNo);
            console.log(guestNo);
        }
    }


    const template = `
       <!-- header start -->
        <div id="header">
            <h1>
                <a href="">방명록 JAVASCRIPT</a>
            </h1>
        </div>
        <!-- header end -->
        <!-- navigation start-->
        <div id="navigation">
            <div>
                <p>
                    <strong>메 뉴</strong>
                </p>
                <ul>
                    <li><a href="#guest_main">방명록홈</a></li>
                    <li><a href="#guest_list">방명록리스트</a></li>
                    <li><a href="#guest_write_form">방명록쓰기</a></li>
                    <li><a href="http://127.0.0.1:8080/swagger-ui/index.html">swagger</a></li>
                </ul>
            </div>
        </div>
        <!-- navigation end-->
        <!-- wrapper start -->
        <div id="wrapper">
            <!-- content start -->
            <!-- include_content.jsp start-->

            <div id="content">
             
            </div>
            <!-- include_content.jsp end-->
            <!-- content end -->
        </div>
        <!--wrapper end-->
        <div id="footer">
            <p align="center">Copyright (&copy;) By Kimkyoungho.[김경호] All
                rights reserved.</p>
        </div>
    
    `;
    return template;
};

export { App }