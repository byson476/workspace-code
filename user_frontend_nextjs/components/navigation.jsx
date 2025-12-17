import Link from "next/link"

function Navigation() {
  return (
   <div>
            <ul style={{style:"none"}}>
              <li style={{display:'inline'}}><Link href="/user_login_form">로그인 | </Link></li>
              <li style={{display:'inline'}}><Link href="/">메인 | </Link></li>
              <li style={{display:'inline'}}><Link href="/user_main">유저 메인 | </Link></li>
              <li style={{display:'inline'}}><Link href="/user_view/guard">내정보</Link></li>
            </ul>
    </div>
  )
}
export default Navigation