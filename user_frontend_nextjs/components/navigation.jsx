import Link from "next/link";

export default function Navigation() {
  return (
    <div id="navigation">
      <p>
        <strong>메뉴</strong>
      </p>

      <ul>
        <li>
          <a href="/user_login_form">로그인</a>
        </li>
        <li>
          <a href="/user_write_form">회원가입</a>
        </li>
        <li><a href="/user_view/guard1">내정보</a></li>
        <li><a href="#">로그아웃</a></li>
        <li>
          <a
            href="http://localhost:8080/swagger-ui/index.html"
            target="_blank"
            rel="noreferrer"
          >
            Swagger
          </a>
        </li>
      </ul>
    </div>

  );
}