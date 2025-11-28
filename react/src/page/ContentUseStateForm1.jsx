import React, { useState } from 'react'

function ContentUseStateForm1() {
    console.log(">>>> component update[ContentUseStateForm1]");
    let[userId,setUserId]= useState("");
    let[password,setPassword]= useState("");
    let[name,setName]= useState("");
    let[email,setEmail]= useState("");
    
    let user={
        userId,
        password,
        name,
        email
    }
    console.log(user);
    const onChangeUserId=(e)=>{
        setUserId(e.target.value);
    }
    const onChangePassword=(e)=>{
        setPassword(e.target.value);
    }
    const onChangeName=(e)=>{
        setName(e.target.value);
    }
    const onChangeEmail=(e)=>{
        setEmail(e.target.value);
    }
    const joinButtonAction=(e)=>{
        console.log(">>회원가입(button)",user);
    }
    const joinSubmitButtonAction=(e)=>{
        console.log(">>회원가입(submit button)",user);
        e.preventDefault();
    }
  return (
    <div className='content'>
      <h3>useState로 폼입력관리하기1</h3>
      <form onSubmit={joinSubmitButtonAction}>
        아이디:<input type='text' value={userId} 
                onChange={onChangeUserId}/><br/>
        패쓰워드:<input type='password' value={password}
                onChange={onChangePassword}/><br/>
        이름:<input type='text' value={name}
                onChange={onChangeName}/><br/>
        이메일:<input type='text' value={email}
                onChange={onChangeEmail}/><br/>
        <input type='button' value="가입[button]" 
            onClick={joinButtonAction}/>
        <input type='submit' value="가입[submit button]"/>
    </form>
    </div>
    
  )
}

export default ContentUseStateForm1
