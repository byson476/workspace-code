import React from 'react'

function ContentUseStateForm1() {
  return (
    <div className='content'>
      <h3>useState로 폼입력관리하기1</h3>
      <form >
        아이디:<input type='text'/><br/>
        패쓰워드:<input type='password'/><br/>
        이름:<input type='text'/><br/>
        이메일:<input type='text'/><br/>
        <input type='button' value="가입[button]"/>
        <input type='submit' value="가입[submit button]"/>
    </form>
    </div>
    
  )
}

export default ContentUseStateForm1
