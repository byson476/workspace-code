
import { useNavigate, useParams } from "react-router-dom";
import { useEffect, useState } from "react";
import * as guestApi from '../api/guestApiAxios'

function GuestView() {

  const { guestNo } = useParams();
  const navigate = useNavigate();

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
      console.log(responseJsonObject);
      if (responseJsonObject.status === 1) {
        setGuest(responseJsonObject.data[0]);
      } else {
        /* {
            "msg": "게시물이존재하지않습니다.",
            "data": [],
            "status": 2
          }*/
        alert('게시물이 존재하지않습니다.');
        navigate('/guest_list');
        return;
      }
    })();

  }, [guestNo]);

  /*******************삭제함수******************/
  const guestRemoveAction = async () => {
    if (!window.confirm('삭제하시곘습니까?')) {
      return;
    }
    const responseJsonObject = await guestApi.guestRemoveAction(guestNo);
    console.log(responseJsonObject);
    if (responseJsonObject.status === 1) {
      navigate('/guest_list');
    } else {
      alert('삭제실패');
    }
  };
  /********************************************/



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
                    &nbsp;&nbsp;<b>방명록 관리 - 방명록 상세보기</b>
                  </td>
                </tr>
              </tbody>
            </table>
            <form name="f" method="post">
              <input type="hidden" name="guest_no" value="3" />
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
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestNo}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      이름
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestName}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      이메일
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestEmail}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      날짜
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestDate.substring(0, 10)}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      홈페이지
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestHomepage}
                    </td>
                  </tr>
                  <tr>
                    <td width="100" align="center" bgcolor="E6ECDE" height="22">
                      제목
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestTitle}
                    </td>
                  </tr>
                  <tr>
                    <td
                      width="100"
                      align="center"
                      bgcolor="E6ECDE"
                      height="110"
                    >
                      내용
                    </td>
                    <td
                      width="490"
                      bgcolor="ffffff"
                      align="left"
                      style={{ paddingLeft: 10 }}
                    >
                      {guest.guestContent}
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
                      value="수정"
                      onClick={() => {
                        navigate(`/guest_modify_form/${guestNo}`)
                      }}
                    />
                    &nbsp; <input type="button" value="삭제" onClick={guestRemoveAction} />
                    &nbsp;{" "}
                    <input type="button" value="목록" onClick={() => {
                      navigate('/guest_list');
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
export { GuestView };
