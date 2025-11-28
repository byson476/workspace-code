import React, { useState } from 'react'

function ContentUseState() {

  console.log(">>>> component update [function ContentUseState실행]");
  /*
  let returnArray = useState(0);
  let count=returnArray[0];
  let setCount=returnArray[1];
  */
  let [count,setCount]=useState(0);
  const onIncrease = () => {
    setCount(count + 1);

  }
  const onDecrease = () => {
    setCount(count - 1);

  }
  return (
    <div className='content'>
      <h3>useState[Hook]</h3>
      <h4>카운트 {count}</h4>
      <button onClick={onDecrease}>-</button>
      <button onClick={onIncrease}>+</button>
    </div>
  )
}

export default ContentUseState
