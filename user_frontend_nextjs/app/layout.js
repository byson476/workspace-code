
export const metadata = {
  title: '사용자 관리',
  // 다른 메타 정보들 (예: description, openGraph 등)을 추가할 수 있습니다.
  description: '사용자를 관리하는 페이지입니다.',
};
export const viewport = {
  // <meta name="viewport" content="width=device-width, initial-scale=1.0" /> 에 해당
  // viewport는 기본적으로 설정되지만, 명시적으로 설정할 수 있습니다.
  width: "device-width",
  initialScale: 1.0,
};
export default function RootLayout({ children }) {
  return (
    <html>
     
      <body>
        <div id="container">
          {/* header start */}
          <div id="header">
            <h1>
              <a href="user_main">회원관리 SPRING</a>
            </h1>
          </div>
          {/* header end */}
          {/* navigation start */}
          <div id="navigation">
            <p>
              <strong>메 뉴</strong>
            </p>
            <ul>
              <li>
                <a href="user_login_form">로그인</a>
              </li>
              <li>
                <a href="user_write_form">회원가입</a>
              </li>
            </ul>
          </div>
          {/* navigation end */}

          <div id="wrapper">
            <div id="content">
              <img
                src="image/enter.jpg"
                width="540"
                height="350px"
                style={{margin: '10px'}}
              />
            </div>
          </div>
          {/* footer start */}
          <div id="footer">
            <p align="center">
              Copyright (&copy;) By Kimkyoungho.[김경호] All rights reserved.
            </p>
          </div>
          {/* footer end */}
        </div>
      </body>
    </html>
  );
}
