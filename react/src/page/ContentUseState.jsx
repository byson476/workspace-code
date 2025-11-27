import React from 'react'

function ContentUseState() {
  let count=0;  
  
  const onIncrease=()=>{
    count= count+1;
    console.log(count);
  }
  const onDecrease=()=>{
    count= count-1;
    console.log(count);
  }
  return (
    <div className='content'>
      <h3>useState[Hook]</h3>
      <h4>{count}</h4>
      <button onClick={onIncrease}>+</button>
      <button onClick={onDecrease}>-</button>
    </div>
  )
}

export default ContentUseState
