import * as userApi from '../api/userApi.js';
import * as ResponseStatusCode from '../pages/ResponseStatusCode.js';
import * as ResponseMessage from '../pages/ResponseMessage.js';

export const UserViewPage = async (userId) => {
	/****************회원탈퇴함수*************/
	const userDeleteAction=async()=>{
		const responseJsonObject= await userApi.userDeleteAction(userId);
		console.log(responseJsonObject);
		
		if(responseJsonObject.status==ResponseStatusCode.UNAUTHORIZED_USER){
			alert(responseJsonObject.message);
			window.location.hash='#user_main';
			return;
		}

		location.hash='#user_main';
		//location.href='index.html';
	}
	/****************************************/
	const responseJsonObject =await userApi.userView(userId);
	if(responseJsonObject.status==ResponseStatusCode.UNAUTHORIZED_USER){
		alert(responseJsonObject.message);
		window.location.hash='#user_main';
		return;
	}
	const user = responseJsonObject.data;
	const template = `<table border="0" cellpadding="0" cellspacing="0">
	<tbody>
		<tr>
			<td>
				<!--contents--> <br>
				<table style="padding-left: 10px" border="0" cellpadding="0"
					cellspacing="0">
					<tbody>
						<tr>
							<td bgcolor="f4f4f4" height="22">&nbsp;&nbsp;<b>사용자 관리 -
									사용자 정보보기</b></td>
						</tr>
					</tbody>
				</table> <!-- view Form  -->
				<form name="f" method="post">
					<input type="hidden" name="userId" value="${user.userId}">
					<table border="0" cellpadding="0" cellspacing="1" width="590"
						bgcolor="BBBBBB">
						<tbody>
							<tr>
								<td width="100" align="center" bgcolor="E6ECDE" height="22">사용자
									아이디</td>
								<td width="490" bgcolor="ffffff" style="padding-left: 10">
									${user.userId}</td>
							</tr>
							<tr>
								<td width="100" align="center" bgcolor="E6ECDE" height="22">이름</td>
								<td width="490" bgcolor="ffffff" style="padding-left: 10">
									${user.name}</td>
							</tr>
							<tr>
								<td width="100" align="center" bgcolor="E6ECDE" height="22">이메일
									주소</td>
								<td width="490" bgcolor="ffffff" style="padding-left: 10">
									${user.email}</td>
							</tr>
						</tbody>
					</table>
				</form> <br>
				<table border="0" cellpadding="0" cellspacing="1">
					<tbody>
						<tr>
							<td align="center">
							<input type="button" value="수정폼" data-navigate="#user_modify_form/${user.userId}" >&nbsp; 
							<input type="button" value="탈퇴" id="btn_user_delete_action" > &nbsp;</td>
						</tr>
					</tbody>
				</table>
			</td>
		</tr>
	</tbody>
</table>`;
	document.querySelector('#content').innerHTML = template;
	document.querySelector('#btn_user_delete_action').onclick=userDeleteAction;

}
