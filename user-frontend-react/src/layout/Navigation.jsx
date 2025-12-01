import React from 'react'

function Navigation() {
  return (
       <div id="navigation">
        <p>
          <strong>메뉴</strong>
        </p>
        <ul>
          {/* 로그인전 */}
          <li>
            <a href="/user_login_form">로그인</a>
          </li>
          <li>
            <a href="/user_write_form">회원가입</a>
          </li>
          {/*   로그인후 
          <li>
            <a href="/user_view/guard1">guard1 님</a>
          </li>
          <li>
            <a href="/user_view/guard1">내정보</a>
          </li>
          <li>
            <a href="/">로그아웃</a>
          </li>
          */}
        </ul>
      </div>
  )
}

export default Navigation
