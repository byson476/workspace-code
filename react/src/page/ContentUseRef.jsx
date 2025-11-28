import React, { useRef, useState } from 'react'



const ContentUseRef = () => {
    const inputElementRef=useRef();
    const formElementRef=useRef();
    //console.log(">>>>",formElementRef.current);
    //console.log(">>>>",inputElementRef.current);
    const [text,setText]=useState('');
    
    const handleOnClick = (e) => {
        if(text.length===0){
            alert('입력하세요');
            inputElementRef.current.focus();
            return;
        }
        alert(text);
    }



    return (
        <div className='content'>
            <h3>useRef</h3>
            <form ref={formElementRef} >
                <input ref={inputElementRef} type="text" value={text}  onChange={(e)=>{
                    setText(e.target.value);
                }}  />
                <input type='button' onClick={handleOnClick} value="작성완료" />
            </form>
        </div>
    )
}

export default ContentUseRef
