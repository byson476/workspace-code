"use client";
import { useState } from "react";
import { useRouter } from "next/navigation";
import * as guestApi from "@/lib/api/guestApiAxios";
export default function GuestWriteFormPage() {
  const router = useRouter();
  const [guest, setGuest] = useState({
    guestNo: null,
    guestName: "",
    guestEmail: "",
    guestHomepage: "",
    guestTitle: "",
    guestDate: "",
    guestContent: ""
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
  const [submitting, setSubmitting] = useState(false);
  const validateGuestWriteForm = () => {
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

  const onChangeGuestForm = (e) => {
    setGuest({
      ...guest,
      [e.target.name]: e.target.value
    });
    setMessage({
      ...message,
      [e.target.name]: ""
    });
    console.log('onChange >>>>', guest);
  }
  const guestWriteAction = async (e) => {
    if (!validateGuestWriteForm()) return;
    setSubmitting(true);
    // 방명록 쓰기 로직은 나중에 추가 
    const responseJsonObject = await guestApi.guestWriteAction(guest);
    console.log(responseJsonObject);
    setSubmitting(false);
    router.push("/guest_list");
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
              <form id="guest_write_form" name="f" method="post">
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
                        &nbsp;&nbsp;<font color="red">{message.guestName}</font>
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
                        &nbsp;&nbsp;<font color="red">{message.guestEmail}</font>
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
                        &nbsp;&nbsp;<font color="red">{message.guestHomepage}</font>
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
                        &nbsp;&nbsp;<font color="red">{message.guestTitle}</font>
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
                        &nbsp;&nbsp;<font color="red">{message.guestContent}</font>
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
                        value={submitting ? "처리중..." : "방명록쓰기"}
                        disabled={submitting}
                        id="btn_guest_write_action"
                        onClick={guestWriteAction}
                      />
                      &nbsp;
                      <input
                        type="button"
                        id="btn_guest_list_btn"
                        value="방명록목록"
                        onClick={() => {
                          router.push('/guest_list');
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

