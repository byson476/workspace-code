import React from 'react'

function ContentParent({children}) {
    
  return (
    <div className='content'>
        <h3>Parent Element</h3>
        {children}
    </div>
  )
}

export default ContentParent
