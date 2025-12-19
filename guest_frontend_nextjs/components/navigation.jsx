"use client";

import Link from "next/link";


export default function Navigation() {


  return (
    <div id="navigation">
      <div>
        <p>
          <strong>메 뉴</strong>
        </p>
        <ul>
          <li><Link href="/guest_main"> 방명록홈</Link></li>
          <li><Link href="/guest_list">방명록리스트</Link></li>
          <li><Link href="/guest_write_form">방명록쓰기</Link></li>
        </ul>
      </div>
    </div>
  );
}
