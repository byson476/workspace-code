import React from 'react'
import { Link } from 'react-router-dom'

function Navigation() {
  return (
       <div id="navigation">
        <p>
          <strong>메뉴</strong>
        </p>
        <ul>
          {/* 로그인전 */}
          <li>
            <Link to={`/user_login_form`}>로그인</Link>
          </li>
          <li>
            <Link to={`/user_write_form`}>회원가입</Link>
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
