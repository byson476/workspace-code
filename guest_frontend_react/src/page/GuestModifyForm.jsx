import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import * as guestApi from "../api/guestApiAxios"

function GuestModifyForm() {
  const { guestNo } = useParams();
  const navigate = useNavigate();
  const [guest, setGuest] = useState({
    guestNo: guestNo,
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
    const { name, value } = e.target;
    setGuest(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const validateForm = () => {
    const validationRules = [
      { field: 'guestName', message: '이름을 입력하십시요.' },
      { field: 'guestEmail', message: '이메일을 입력하십시요.' },
      { field: 'guestHomepage', message: '홈페이지를 입력하십시요.' },
      { field: 'guestTitle', message: '제목을 입력하십시요.' },
      { field: 'guestContent', message: '내용을 입력하십시요.' }
    ];

    for (const rule of validationRules) {
      if (!guest[rule.field] || guest[rule.field].trim() === '') {
        alert(rule.message);
        return false;
      }
    }
    return true;
  };

  const guestModifyAction = async () => {
    if (!validateForm()) {
      return;
    }

    try {
      const responseJsonObject = await guestApi.guestModifyAction(guest);
      navigate(`/guest_view/${responseJsonObject.data[0].guestNo}`);
    } catch (error) {
      console.error('수정 실패:', error);
      alert('수정 중 오류가 발생했습니다.');
    }
  };

  const handleListClick = () => {
    navigate('/guest_list');
  };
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
            <form name="f" method="post">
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
                      />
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
                      id="btn_guest_modify_action"
                      onClick={guestModifyAction}
                    />{" "}
                    &nbsp;{" "}
                    <input 
                      id="btn_guest_list" 
                      type="button" 
                      value="목록"
                      onClick={handleListClick}
                    />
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
