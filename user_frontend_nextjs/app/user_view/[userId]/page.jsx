"use client"
import { useParams } from "next/navigation";


export default function UserViewPage() {
  const{userId}= useParams();


  return (
    <div>
      <h1>유져뷰 페이지[/user_view]</h1>
      <h3>parameter : {userId}</h3>
    </div>
  );
}
