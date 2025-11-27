import React from 'react'
import "./Content.css";
function ContentJSX() {
  const number1=1;
  const number2=2;
  const number3=3;
  const name1='김경호';  
  const name2='김경수';
  const isMarried1=true;
  const isMarried2=false;
  const guest={
    guestNo:1,
    guestName:'KIM'
  }
 const {guestNo,guestName}=guest;
  return (
    <div className="content">
      <h3>JSX[JavaScript eXtensible]</h3>
      <ul>
        <li>{number1+number2}</li>
        <li>{name1+" "+name2}</li>
        <li>{isMarried1}</li>
        <li>{isMarried2? '유부초밥':'김밥'}</li>
        <li>{number3} 는 {number3%2==0 ? ' 짝수':'홀수'}</li>
        <li>{guest.guestNo},{guest.guestName}</li>
        <li>{guestNo},{guestName}</li>

      </ul>
    </div>
  )
}

export default ContentJSX
