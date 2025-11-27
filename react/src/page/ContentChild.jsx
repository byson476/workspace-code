import React from 'react'

function ContentChild({name,age}) {
  return (
    <div style={{backgroundColor:'pink'}}>
      <h5>ContentChild-{name}[{age}]</h5>
    </div>
  )
}

export default ContentChild
