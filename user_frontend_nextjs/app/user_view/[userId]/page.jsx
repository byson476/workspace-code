export default function UserViewPage() {
  return (
    <table border="0" cellPadding="0" cellSpacing="0">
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
                  <td bgcolor="#f4f4f4" height="22">
                    &nbsp;&nbsp;<b>사용자 관리 - 사용자 정보보기</b>
                  </td>
                </tr>
              </tbody>
            </table>

            <form name="f" method="post">
              <input type="hidden" value="guard1" name="userId" />

              <table
                border="0"
                cellPadding="0"
                cellSpacing="1"
                width="590"
                bgcolor="#BBBBBB"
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
                      bgcolor="#ffffff"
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
                      이름
                    </td>
                    <td
                      width="490"
                      bgcolor="#ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      김경호1
                    </td>
                  </tr>

                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="#E6ECDE"
                      height="22"
                    >
                      이메일 주소
                    </td>
                    <td
                      width="490"
                      bgcolor="#ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      guard1@korea.com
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
                    <input
                      id="btn_user_modify_form"
                      type="button"
                      value="수정폼"
                    />
                    &nbsp;
                    <input
                      id="btn_user_delete_action"
                      type="button"
                      value="탈퇴"
                    />
                    &nbsp;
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
