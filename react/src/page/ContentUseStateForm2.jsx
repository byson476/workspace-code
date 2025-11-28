import React, { useState } from 'react'

function ContentUseStateForm2() {
    console.log(">>>> component update[ContentUseStateForm2]");
    let initUser={
        userId:'',
        password:'',
        name:'',
        email:''
    }
    const [user,setUser]=useState(initUser);
    console.log(user);
    
    const onUserChangeForm=(e)=>{
        console.log(e.target.value);
        setUser({
            ...user,
            [e.target.name]:e.target.value
        });
    }

    const joinButtonAction=()=>{
        console.log(">>회원가입(button)",user);
        if(user.email==null || user.email.trim()===''){
            alert('email입력해요!!!');
        }
    }
    const joinSubmitButtonAction=(e)=>{
        console.log(">>회원가입(submit button)",user);
        e.preventDefault();
    }
  return (
    <div className='content'>
      <h3>useState로 폼입력관리하기2</h3>
      <form onSubmit={joinSubmitButtonAction}>
        아이디:<input type='text' name="userId" value={user.userId} 
                onChange={onUserChangeForm} /><br/>
        패쓰워드:<input type='password' name="password" value={user.password}
                onChange={onUserChangeForm}/><br/>
        이름:<input type='text'name="name" value={user.name}
                onChange={onUserChangeForm}/><br/>
        이메일:<input type='text' name="email" value={user.email}
                onChange={onUserChangeForm}/><br/>
        <input type='button' value="가입[button]" 
            onClick={joinButtonAction}/>
        <input type='submit' value="가입[submit button]"/>
    </form>
    </div>
    
  )
}

export default ContentUseStateForm2
