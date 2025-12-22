"use client";

import { useEffect, useState } from "react";
import { useParams, useRouter } from "next/navigation";
import * as guestApi from "@/lib/api/guestApiAxios";
export default function GuestViewPage() {
  const { guestNo } = useParams();
  const router = useRouter();

  const [loading, setLoading] = useState(true);

  const [guest, setGuest] = useState({
    guestNo: 1,
    guestName: "김경호1",
    guestEmail: "guard1@gmail.com",
    guestHomepage: "http://www.guard1.com",
    guestTitle: "방명록제목1",
    guestDate: "2024-06-01",
    guestContent: "방명록내용1",
  });

  useEffect(() => {
    (async () => {
      setLoading(true);
      const responseJsonObject = await guestApi.guestView(guestNo);
      setGuest(responseJsonObject.data[0]);
      setLoading(false);
    })();
  }, [guestNo]);


  /******************삭제함수**************/
  const guestRemoveAction = async () => {
    if (!window.confirm("삭제하시겠습니까?")) {
      return;
    }
    const responseJsonObject = await guestApi.guestRemoveAction(guestNo);
    console.log(responseJsonObject);
    if (responseJsonObject.status === 1) {
      router.push("/guest_list");
    } else {
      alert('삭제실패');
    }

  };
  /****************************************/

  return (
    <table border="0" cellPadding="0" cellSpacing="0">
      <tbody>
        <tr>
          <td>
            <br />
            <table style={{ paddingLeft: 10 }} border="0" cellPadding="0" cellSpacing="0">
              <tbody>
                <tr>
                  <td bgcolor="f4f4f4" height="22">
                    &nbsp;&nbsp;<b>방명록 관리 - 방명록 상세보기</b>
                  </td>
                </tr>
              </tbody>
            </table>
            {loading ? <p style={{ padding: "10px" }}>loading...</p> : null}
            {!loading ?
              <>
                <form name="f" method="post">
                  <input type="hidden" name="guest_no" value="3" />
                  <table border="0" cellPadding="0" cellSpacing="1" width="590" bgcolor="BBBBBB">
                    <tbody>
                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          번호
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestNo}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          이름
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestName}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          이메일
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestEmail}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          날짜
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestDate.substring(0, 10)}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          홈페이지
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestHomepage}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="22">
                          제목
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
                          {guest.guestTitle}
                        </td>
                      </tr>

                      <tr>
                        <td width="100" align="center" bgcolor="E6ECDE" height="110">
                          내용
                        </td>
                        <td width="490" bgcolor="ffffff" align="left" style={{ paddingLeft: 10 }}>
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
                          id="btn_guest_modify_form"
                          guest_no="1"
                          onClick={() => {
                            router.push(`/guest_modify_form/${guest.guestNo}`);
                          }}
                        />
                        &nbsp;
                        <input type="button" value="삭제" onClick={guestRemoveAction} />
                        &nbsp;
                        <input
                          type="button"
                          value="목록"
                          id="btn_guest_list"
                          onClick={() => {
                            router.push("/guest_list");
                          }}
                        />
                      </td>
                    </tr>
                  </tbody>
                </table>
              </> : null}
          </td>
        </tr>
      </tbody>
    </table>
  );
}
