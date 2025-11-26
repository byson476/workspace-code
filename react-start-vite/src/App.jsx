
import penguin2 from './assets/penguin2.gif'
import penguin3 from './penguin3.gif'
import './App.css'
import { Footer } from './Footer';
import axios from 'axios';

function App() {
  axios('http://www.naver.com');
 const title = '리액트앱';
  return (
    <>
       <div className="App">
      <h1>{title}</h1>
      <div style={{ backgroundColor: 'aliceblue', fontWeight: 900 }}>
        리액트를배울려고 합니다.
        <br />
        <img src="/penguin1.gif" alt='logo' width="30px" height="30px" />
        <img src={penguin2} alt='logo' width="30px" height="30px" />
        <img src={penguin3} alt='logo' width="30px" height="30px" />
        <br />
        <br />
        <br />
        <br />
        <br />
      </div>
      <hr />
      <Footer />

    </div>
    </>
  )
}

export default App
