"use client";
import { useEffect, useState } from "react";
import { useParams, useRouter } from "next/navigation";
import * as guestApi from "@/lib/api/guestApiAxios"

export default function GuestModifyFormPage() {
  const {guestNo}=useParams();
  const router = useRouter();
  const [guest, setGuest] = useState({
    guestNo: 1,
    guestName: "김경호1",
    guestEmail: "guard1@gmail.com",
    guestHomepage: "http://www.guard1.com",
    guestTitle: "방명록제목1",
    guestDate: "2024-06-01",
    guestContent: "방명록내용1",
  });
  const [message, setMessage] = useState({
    guestNo: "",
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
    })();
  }, [guestNo]);

  const onChangeGuestForm = (e) => {
    setGuest({
      ...guest,
      [e.target.name]: e.target.value
    });
    setMessage({
      ...message,
      [e.target.name]: ""
    });
  }
  const validateGuestModifyForm = () => {
    if (!guest.guestName.trim()) {
      setMessage({ guestName: "이름을 입력하세요" });
      return false;
    }
    if (!guest.guestEmail.trim()) {
      setMessage({ guestEmail: "이메일을 입력하세요" });
      return false;
    }
    if (!guest.guestHomepage.trim()) {
      setMessage({ guestHomepage: "홈페이지를 입력하세요" });
      return false;
    }
    if (!guest.guestTitle.trim()) {
      setMessage({ guestTitle: "제목을 입력하세요" });
      return false;
    }
    if (!guest.guestContent.trim()) {
      setMessage({ guestContent: "내용을 입력하세요" });
      return false;
    }
    return true;
  };
  /**************************수정함수**************************/
  const guestModifyAction = async () => {

    if (!validateGuestModifyForm()) {
      return;
    }
    // 수정 로직은 나중에 추가
    const responseJsonObject = await guestApi.guestModifyAction(guest);
    console.log(responseJsonObject);
    router.push(`/guest_view/${responseJsonObject.data[0].guestNo}`)
  }
  /************************************************************/
  return (
    <table border="0" cellPadding="0" cellSpacing="0">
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
                    &nbsp;&nbsp;<b>방명록 관리 - 방명록 수정</b>
                  </td>
                </tr>
              </tbody>
            </table>
            <form name="f" method="post">
              <input
                type="hidden"
                name="guestNo"
                value={guest.guestNo}
               
              />
              <table
                border="0"
                cellPadding="0"
                cellSpacing="1"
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
                      &nbsp;&nbsp;<font color="red">{message.guestName}</font>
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
                      &nbsp;&nbsp;<font color="red">{message.guestHomepage}</font>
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
                      &nbsp;&nbsp;<font color="red">{message.guestEmail}</font>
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
                      &nbsp;&nbsp;<font color="red">{message.guestTitle}</font>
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
                        
                      </textarea>
                      &nbsp;&nbsp;<font color="red">{message.guestContent}</font>
                    </td>
                  </tr>
                </tbody>
              </table>
            </form>

            <table width="590" border="0" cellPadding="0" cellSpacing="0">
              <tbody>
                <tr>
                  <td align="center">
                    <input
                      type="button"
                      value="수정"
                      id="btn_guest_modify_action"
                      onClick={guestModifyAction}
                    />{" "}
                    &nbsp;{" "}
                    <input id="btn_guest_list" type="button" value="목록" />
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

