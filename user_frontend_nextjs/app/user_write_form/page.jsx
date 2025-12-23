"use client"

import { useRouter } from "next/navigation";
import { useState } from "react";
import * as userApi from "@/lib/api/userApi";
import * as responseMessage from "@/lib/api/responseMessage";
import * as responseStatusCode from "@/lib/api/responseStatusCode";


export default function UserWriteFormPage() {
  const router = useRouter();
  const [user, setUser] = useState({
    userId: "",
    password: "",
    password2: "",
    name: "",
    email: "",
  });
  const [message, setMessage] = useState({
    common: "",
    userId: "",
    password: "",
    password2: "",
    name: "",
    email: "",
  });
  const handleOnChangeUserWriteForm = (e) => {
    const { name, value } = e.target;
    /*  setUser({
       ...user,
       [name]:value
       }); */

    setUser((prevUser) => {
      return {
        ...prevUser,
        [name]: value
      }
    });
    setMessage({
      [name]: ""
    });
  }
  const validateUserWriteForm = () => {
    if (!user.userId.trim()) {
      setMessage({ userId: "사용자 아이디를 입력하세요" });
      return false;
    }
    if (!user.password.trim()) {
      setMessage({ password: "비밀번호를 입력하십시요." });
      return false;
    }

    if (!user.password2.trim()) {
      setMessage({ password2: "비밀번호확인을 입력하십시요" });
      return false;
    }
    if (!user.name.trim()) {
      setMessage({ name: "이름을 입력하십시요." });
      return false;
    }
    if (!user.email.trim()) {
      setMessage({ email: "이메일 주소를 입력하십시요.", });
      return false;
    }
    if (user.password !== user.password2) {
      setMessage({ common: "비밀번호와 비밀번호 확인은 일치하여야합니다." });
      return false;
    }
    return true;
  }
  const userWriteAction = async () => {
    if (!validateUserWriteForm()) return;
    const responseJsonObject =
      await userApi.userWriteAction(user);
    console.log(">>> UserWriteFormPage userWriteAction :", responseJsonObject);
    switch (responseJsonObject.status) {
      case responseStatusCode.CREATED_USER:
        router.push('/user_login_form');
        router.refresh();
        break;
      case responseStatusCode.CREATE_FAIL_EXISTED_USER:
        setMessage({userId:responseMessage.CREATE_FAIL_EXISTED_USER});
        break;  
    }

  }


  return (
    <table width="0" border="0" cellPadding="0" cellSpacing="0">
      <tbody>
        <tr>
          <td>
            <br />
            <table
              style={{ paddingLeft: "10px" }}
              border="0"
              cellPadding="0"
              cellSpacing="0"
            >
              <tbody>
                <tr>
                  <td bgcolor="f4f4f4" height="22">
                    &nbsp;&nbsp;<b>사용자 관리 - 회원 가입</b>
                  </td>
                </tr>
              </tbody>
            </table>

            <form name="f" method="post">
              <table
                border="0"
                cellPadding="0"
                cellSpacing="1"
                width="590"
                bgcolor="BBBBBB"
              >
                <tbody>
                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="22"
                    >
                      사용자 아이디
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                      align="left"
                    >
                      <input
                        type="text"
                        style={{ width: "150px" }}
                        name="userId"
                        onChange={handleOnChangeUserWriteForm}
                        value={user.userId}
                      />
                      &nbsp;&nbsp;
                      <font color="red">{message.userId}</font>
                    </td>
                  </tr>
                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="22"
                    >
                      비밀번호
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                      align="left"
                    >
                      <input
                        type="password"
                        style={{ width: "150px" }}
                        name="password"
                        onChange={handleOnChangeUserWriteForm}
                      />
                      &nbsp;&nbsp;
                      <font color="red">{message.password}</font>
                    </td>
                  </tr>

                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="22"
                    >
                      비밀번호 확인
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                      align="left"
                    >
                      <input
                        type="password"
                        style={{ width: "150px" }}
                        name="password2"
                        onChange={handleOnChangeUserWriteForm}
                      />
                      &nbsp;&nbsp;
                      <font color="red">{message.password2}</font>
                    </td>
                  </tr>

                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="22"
                    >
                      이름
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                      align="left"
                    >
                      <input
                        type="text"
                        style={{ width: "150px" }}
                        name="name"
                        onChange={handleOnChangeUserWriteForm}
                      />
                      &nbsp;&nbsp;
                      <font color="red">{message.name}</font>
                    </td>
                  </tr>

                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="22"
                    >
                      이메일 주소
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                      align="left"
                    >
                      <input
                        type="text"
                        style={{ width: "150px" }}
                        name="email"
                        onChange={handleOnChangeUserWriteForm}
                      />
                      &nbsp;&nbsp;
                      <font color="red">{message.email}</font>
                    </td>
                  </tr>

                </tbody>
              </table>

            </form>
            <font color="red">{message.common}</font>
            <br />

            <table border="0" cellPadding="0" cellSpacing="1">
              <tbody>
                <tr>
                  <td align="center">
                    <input
                      type="button"
                      id="btn_user_write_action"
                      value="회원 가입"
                      onClick={userWriteAction}
                    />
                    &nbsp;
                    <input type="button" value="로그인폼" onClick={() => router.push("/user_login_form")} />
                  </td>
                </tr>
              </tbody>
            </table>

          </td>
        </tr>
      </tbody>
    </table>
  );
}
