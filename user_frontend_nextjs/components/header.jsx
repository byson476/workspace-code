import Link from "next/link";

export default function Header() {
  return (
    <div id="header">
      <h1>
        <Link href="/user_main">
          회원관리 NEXT.JS FRONTEND
        </Link>
      </h1>
    </div>
  );
}