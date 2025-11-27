
import { useNavigate, useParams } from "react-router-dom";
import { useEffect, useRef, useState } from "react";
import * as guestApi from "../api/guestApiAxios.js";

function GuestModifyForm() {
  const { guestNo } = useParams();
  const navigate = useNavigate();
  const modifyFormRef = useRef();

  const [guest, setGuest] = useState({
    guestNo: 0,
    guestName: "",
    guestEmail: "",
    guestHomepage: "",
    guestTitle: "",
    guestDate: "",
    guestContent: ""
  });

  useEffect(() => {
    (async () => {
      const responseJsonObject = await guestApi.guestView(guestNo);
      setGuest(responseJsonObject.data[0]);
      console.log(responseJsonObject);
    })();


  }, [guestNo]);

  const onChangeGuestForm = (e) => {
    setGuest({
      ...guest,
      [e.target.name]: e.target.value
    });

  }

  /**********************수정함수********************** */
  const guestModifyAction = async () => {
    const guestForm = modifyFormRef.current;

    if (guestForm.guestName.value === "") {
      alert("이름을 입력하십시요.");
      guestForm.guestName.focus();
      return;
    }
    if (guestForm.guestEmail.value === "") {
      alert("이메일을 입력하십시요.");
      guestForm.guestEmail.focus();
      return;
    }
    if (guestForm.guestHomepage.value === "") {
      alert("홈페이지를 입력하십시요.");
      guestForm.guestHomepage.focus();
      return;
    }
    if (guestForm.guestTitle.value === "") {
      alert("제목을 입력하십시요.");
      guestForm.guestTitle.focus();
      return;
    }
    if (guestForm.guestContent.value === "") {
      alert("내용을 입력하십시요.");
      guestForm.guestContent.focus();
      return;
    }

    const responseJsonObject = await guestApi.guestModifyAction(guest);
    console.log(responseJsonObject);
    navigate(`/guest_view/${responseJsonObject.data[0].guestNo}`);



  }




  /************************************************* */

  return (
    <table border="0" cellpadding="0" cellspacing="0">
      <tbody>
        <tr>
          <td>
            <br />
            <table
              style={{ paddingLeft: 10 }}
              border="0"
              cellpadding="0"
              cellspacing="0"
            >
              <tbody>
                <tr>
                  <td bgcolor="f4f4f4" height="22">
                    &nbsp;&nbsp;<b>방명록 관리 - 방명록 수정</b>
                  </td>
                </tr>
              </tbody>
            </table>
            <form ref={modifyFormRef} name="f" method="post">
              <input
                type="hidden"
                name="guestNo"
                value={guest.guestNo}
              />
              <table
                border="0"
                cellpadding="0"
                cellspacing="1"
                width="590"
                bgcolor="BBBBBB"
              >
                <tbody>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      번호
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      {guest.guestNo}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      이름
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        style={{ width: "150px" }}
                        name="guestName"
                        value={guest.guestName}
                        onChange={onChangeGuestForm}

                      />
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      홈페이지
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        style={{ width: "150px" }}
                        name="guestHomepage"
                        value={guest.guestHomepage}
                        onChange={onChangeGuestForm}
                      />
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      이메일
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        style={{ width: "240px" }}
                        name="guestEmail"
                        value={guest.guestEmail}
                        onChange={onChangeGuestForm}
                      />
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      제목
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      <input
                        type="text"
                        style={{ width: "240px" }}
                        name="guestTitle"
                        value={guest.guestTitle}
                        onChange={onChangeGuestForm}

                      />
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      내용
                    </td>
                    <td
                      align="left"
                      width="490"
                      bgcolor="ffffff"
                      style={{ paddingLeft: "10px" }}
                    >
                      <textarea
                        wrap="soft"
                        style={{ width: "240px" }}
                        rows="10"
                        name="guestContent"
                        value={guest.guestContent}
                        onChange={onChangeGuestForm}
                      >
                        우리들세상
                      </textarea>
                    </td>
                  </tr>
                </tbody>
              </table>
            </form>

            <table width="590" border="0" cellpadding="0" cellspacing="0">
              <tbody>
                <tr>
                  <td align="center">
                    <input
                      type="button"
                      value="수정"
                      onClick={guestModifyAction}
                    />
                    &nbsp; &nbsp; &nbsp;
                    <input type="button" value="목록" onClick={() => {
                      navigate(`/guest_list`)
                    }} />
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
export { GuestModifyForm };
