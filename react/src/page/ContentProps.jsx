import React from 'react'

function ContentProps({id,name,address,phone}) {
    
  return (
    <div className='content'>
        <h3>props</h3>
        <ol>
            <li>아이디:{id}</li>
            <li>이름:{name}</li>
            <li>주소:{address}</li>
            <li>전화번호:{phone.join(",")}</li>
        </ol>
    </div>
  )
}

export default ContentProps
