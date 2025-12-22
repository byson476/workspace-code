"use client";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { use, useEffect, useState } from "react";
import * as guestApi from "@/lib/api/guestApiAxios";
export default function GuestListPage() {



  const router = useRouter();
  const [guests, setGuests] = useState([]);
  // 여기에 방명록 리스트를 가져오는 로직을 추가할 수 있습니다.
  useEffect(() => {
    (async () => {

      try{
        const responseJsonObject = await guestApi.guestList();
        console.log(responseJsonObject);
        setGuests(responseJsonObject.data);
        //throw new Error("에러발생!!!");
      }catch(e){
        alert(e.message);
        //alert(e.name);
      }

    })();
  }, []);
  return (
    <>
      <table border={0} cellPadding={0} cellSpacing={0}>
        <tbody>
          <tr>
            <td>
              <br />

              <table
                border={0}
                cellPadding={0}
                cellSpacing={0}
                style={{ paddingLeft: 10 }}
              >
                <tbody>
                  <tr>
                    <td style={{ backgroundColor: "#f4f4f4" }} height={22}>
                      &nbsp;&nbsp;<b>방명록 관리 - 리스트</b>
                    </td>
                  </tr>
                </tbody>
              </table>

              <form name="f" method="post">
                <table
                  border={0}
                  cellPadding={0}
                  cellSpacing={1}
                  width={590}
                  style={{ backgroundColor: "#BBBBBB" }}
                >
                  <tbody>
                    <tr>
                      <td width={50} align="center" style={{ backgroundColor: "#E6ECDE" }} height={22}>
                        번호
                      </td>
                      <td width={300} align="center" style={{ backgroundColor: "#E6ECDE" }}>
                        제목
                      </td>
                      <td width={120} align="center" style={{ backgroundColor: "#E6ECDE" }}>
                        이름
                      </td>
                      <td width={120} align="center" style={{ backgroundColor: "#E6ECDE" }}>
                        날짜
                      </td>
                    </tr>
                    {guests.map((guest) => {
                      return (
                        <tr className="guest_item" key={guest.guestNo}>
                          <td width={50} align="center" style={{ backgroundColor: "#ffffff" }} height={20}>
                            {guest.guestNo}
                          </td>
                          <td width={300} style={{ backgroundColor: "#ffffff", paddingLeft: 10 }}>

                            <Link href={`/guest_view/${guest.guestNo}`}>
                               {guest.guestTitle}
                            </Link >

                          </td>
                          <td width={120} align="center" style={{ backgroundColor: "#ffffff" }}>
                            {guest.guestName}
                          </td>
                          <td width={120} align="center" style={{ backgroundColor: "#ffffff" }}>
                             {guest.guestDate.substring(0,10)}
                          </td>
                        </tr>
                      )
                    }
                    )
                    }
                  </tbody>
                </table>
              </form>

              <table border={0} cellPadding={0} cellSpacing={1} width={590}>
                <tbody>
                  <tr>
                    <td align="right">
                      <input id="btn_guest_write_form" type="button" value="방명록 쓰기"
                        onClick={() => router.push('/guest_write_form')} />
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
