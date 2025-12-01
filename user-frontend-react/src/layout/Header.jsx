import React from 'react'
import { Link } from 'react-router-dom'

function Header() {
  return (
    <div id="header">
        <h1>
          <Link to={`/user_main`}>회원관리 REACT FRONTEND</Link>
        </h1>
      </div>
  )
}

export default Header
