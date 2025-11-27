import React from 'react'

function ContentUseState() {
  let count=0;  
  return (
    <div className='content'>
      <h3>useState[Hook]</h3>
      <h4>{count}</h4>
      <button>+</button>
      <button>-</button>
    </div>
  )
}

export default ContentUseState
