import { useRef, useState } from "react";
import { useNavigate } from "react-router-dom";
import * as guestApi from "../api/guestApiAxios";

function GuestWriteForm() {
  console.log(">> component update[GuestWriteForm]");
  const writeFormRef = useRef();
  const navigate = useNavigate();
  const [guest, setGuest] = useState({
    guestNo: null,
    guestName: "",
    guestEmail: "",
    guestHomepage: "",
    guestTitle: "",
    guestDate: "",
    guestContent: ""
  });
  console.log(guest);
  const onChangeGuestForm = (e) => {
    setGuest({
      ...guest,
      [e.target.name]: e.target.value
    });
    console.log('onChnage >>>>', guest);
  }
  const guestWriteAction = async (e) => {
    const guestForm = writeFormRef.current;
    if (guestForm.guestName.value === '') {
      alert('이름을 입력하십시요.');
      guestForm.guestName.focus();
      return;
    }
    if (guestForm.guestEmail.value == "") {
      alert("이메일을 입력하십시요.");
      guestForm.guestEmail.focus();
      return;
    }
    if (guestForm.guestHomepage.value == "") {
      alert("홈페이지를 입력하십시요.");
      guestForm.guestHomepage.focus();
      return;
    }
    if (guestForm.guestTitle.value == "") {
      alert("제목을 입력하십시요.");
      guestForm.guestTitle.focus();
      return;
    }
    if (guestForm.guestContent.value == "") {
      alert("내용을 입력하십시요.");
      guestForm.guestContent.focus();
      return;
    }
    const responseJsonObject = await guestApi.guestWriteAction(guest);
    console.log(responseJsonObject);

    navigate(`/guest_view/${responseJsonObject.data[0].guestNo}`);
    
  };

  return (
    <>
      <table width="0" border="0" cellPadding="0" cellSpacing="0">
        <tbody>
          <tr>
            <td>
              <br />
              <table
                style={{ paddingLeft: 10 }}
                border="0"
                cellPadding="0"
                cellSpacing="0"
              >
                <tbody>
                  <tr>
                    <td bgcolor="f4f4f4" height="22">
                      &nbsp;&nbsp;<b>방명록 관리 - 방명록 쓰기</b>
                    </td>
                  </tr>
                </tbody>
              </table>
              <form ref={writeFormRef} id="guest_write_form" name="f" method="post">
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
                        이름
                      </td>
                      <td
                        width="490"
                        align="left"
                        bgcolor="ffffff"
                        style={{ paddingLeft: 10 }}
                      >
                        <input
                          type="text"
                          style={{ width: 150 }}
                          name="guestName"
                          value={guest.guestName}
                          onChange={onChangeGuestForm}
                        />
                      </td>
                    </tr>

                    <tr>
                      <td
                        width="100"
                        align="center"
                        bgcolor="E6ECDE"
                        height="22"
                      >
                        이메일
                      </td>
                      <td
                        width="490"
                        align="left"
                        bgcolor="ffffff"
                        style={{ paddingLeft: 10 }}
                      >
                        <input
                          type="text"
                          style={{ width: 150 }}
                          name="guestEmail"
                          value={guest.guestEmail}
                          onChange={onChangeGuestForm}
                        />
                      </td>
                    </tr>
                    <tr>
                      <td
                        width="100"
                        align="center"
                        bgcolor="E6ECDE"
                        height="22"
                      >
                        홈페이지
                      </td>
                      <td
                        width="490"
                        align="left"
                        bgcolor="ffffff"
                        style={{ paddingLeft: 10 }}
                      >
                        <input
                          type="text"
                          style={{ width: 150 }}
                          name="guestHomepage"
                          value={guest.guestHomepage}
                          onChange={onChangeGuestForm}
                        />
                      </td>
                    </tr>
                    <tr>
                      <td
                        width="100"
                        align="center"
                        bgcolor="E6ECDE"
                        height="22"
                      >
                        타이틀
                      </td>
                      <td
                        width="490"
                        align="left"
                        bgcolor="ffffff"
                        style={{ paddingLeft: 10 }}
                      >
                        <input
                          type="text"
                          style={{ width: 240 }}
                          name="guestTitle"
                          value={guest.guestTitle}
                          onChange={onChangeGuestForm}
                        />
                      </td>
                    </tr>
                    <tr>
                      <td
                        width="100"
                        align="center"
                        bgcolor="E6ECDE"
                        height="22"
                      >
                        내용
                      </td>
                      <td
                        width="490"
                        align="left"
                        bgcolor="ffffff"
                        style={{ paddingLeft: 10 }}
                      >
                        <textarea
                          wrap="soft"
                          style={{ width: 240 }}
                          rows="10"
                          name="guestContent"
                          value={guest.guestContent}
                          onChange={onChangeGuestForm}
                        ></textarea>
                      </td>
                    </tr>
                  </tbody>
                </table>
              </form>
              <br />
              <table width="590" border="0" cellPadding="0" cellSpacing="0">
                <tbody>
                  <tr>
                    <td align="center">
                      <input
                        type="button"
                        value="방명록쓰기"
                        id="btn_guest_write_action"
                        onClick={guestWriteAction}
                      />
                      &nbsp;
                      <input
                        type="button"
                        id="btn_guest_list_btn"
                        value="방명록목록"
                        onClick={() => {
                          navigate('/guest_list')
                        }}
                      />
                    </td>
                  </tr>
                </tbody>
              </table>
            </td>
          </tr>
        </tbody>
      </table>
    </>
  );
}
export { GuestWriteForm };
