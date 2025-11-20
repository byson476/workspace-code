import * as userApi from "../api/userApi.js";
import * as ResponseStatusCode from "./ResponseStatusCode.js";
import * as ResponseMessage from "./ResponseMessage.js";

export const UserLeftMenuPage = async () => {
  fetch('http://localhost:8080/user/1');
  /******로그아웃함수***********/
  /****************************/
  const template = `
<p>
	<strong>메뉴</strong>
</p>
<ul>
	<!-- 로그인후 -->
	<il><a href="#">guard1 님</a></li>
		<li><a href="#/user_view/guard1">내정보</a></li>
		<li><a href="#" id="a_user_logout">로그아웃</a></li>
    <!--로그인전 -->
		<li><a href="#/user_login_form">로그인</a></li>
		<li><a href="#/user_write_form">회원가입</a></li>
		<li><a href='http://localhost:8080/swagger-ui/index.html'>Swagger</a></li>
</ul >

  `;
  document.querySelector("#navigation").innerHTML = template;
};