export const App = function () {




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
                    <li><a href="guest_main">방명록홈</a></li>
                    <li><a href="guest_list">방명록리스트</a></li>
                    <li><a href="guest_write_form">방명록쓰기</a></li>
                </ul>
            </div>
        </div>
        <!-- navigation end-->
        <!-- wrapper start -->
        <div id="wrapper">
            <!-- content start -->
            <!-- include_content start-->
            <div id="content">
             
            </div>
            <!-- include_content end-->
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

