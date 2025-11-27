
import './App.css'
import penguin2 from "./assets/images/penguin2.gif";
import Footer from './Footer';
import penguin3 from "./penguin3.gif";

function App() {
 
 const title= "리액트앱";
  return (
    <div>
      <h1>{title}</h1>
      <div style={{backgroundColor:'aliceblue',fontWeight:900}}>리액트를 배울려고합니다.</div>
      <br/>
      <img src='penguin1.gif' width="30px" height="30px"/>
      <img src={penguin2} width="30px" height="30px"/>
      <img src={penguin3} width="30px" height="30px"/>
      <br/>
      <br/>
      <br/>
     
      <br/>
      <br/>
      <hr/>
      <Footer/>
    </div>
  )
}

export default App
