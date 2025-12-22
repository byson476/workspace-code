export const metadata = {
  title: "회원수정폼",
};

export default function UserModifyFormPage() {
  return (
    <table width="0" border="0" cellPadding="0" cellSpacing="0">
      <tbody>
        <tr>
          <td>
            <br />

            <table
              border="0"
              cellPadding="0"
              cellSpacing="0"
              style={{ paddingLeft: "10px" }}
            >
              <tbody>
                <tr>
                  <td bgcolor="f4f4f4" height="22">
                    &nbsp;&nbsp;<b>사용자 관리 - 사용자수정</b>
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
                      align="left"
                      style={{ paddingLeft: "10px" }}
                    >
                      guard1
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
                      align="left"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="password"
                        name="password"
                        style={{ width: "150px" }}
                        defaultValue="1111"
                      />  &nbsp;&nbsp;
                      <font color="red"></font>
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
                      align="left"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="password"
                        name="password2"
                        style={{ width: "150px" }}
                        defaultValue="1111"
                      />
                        &nbsp;&nbsp;
                      <font color="red"></font>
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
                      align="left"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        name="name"
                        style={{ width: "150px" }}
                        defaultValue="김경호1"
                      />  &nbsp;&nbsp;
                      <font color="red"></font>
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
                      align="left"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        name="email"
                        style={{ width: "150px" }}
                        defaultValue="guard1@korea.com"
                      />  &nbsp;&nbsp;
                      <font color="red"></font>
                    </td>
                  </tr>
                </tbody>
              </table>
            </form>

            <br />

            <table border="0" cellPadding="0" cellSpacing="1">
              <tbody>
                <tr>
                  <td align="center">
                    <input type="button" value="수정" />
                    &nbsp;
                    <input type="button" value="취소" />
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
