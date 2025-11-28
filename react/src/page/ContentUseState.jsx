import React, { useState } from 'react'

function ContentUseState() {
  console.log(">>>> component update [function ContentUseState실행]");
  let [count, setCount] = useState(0);

  const onIncrease = () => {
    setCount(count + 1);
  }
  const onDecrease = () => {
    setCount(count - 1);

  }
  return (
    <div className='content'>
      <h3>useState[Hook]</h3>
      <h4>{count}</h4>
      <button onClick={onDecrease}>-</button>
      <button onClick={onIncrease}>+</button>
    </div>
  )
}

export default ContentUseState
