import './App.css';
import Footer from './Footer';
import penguin1 from "./image/penguin1.gif";
import penguin3 from "./penguin3.gif";
function App() {
  const title='리액트앱';
  console.log(penguin3);
  return (
    <div className="App">
        <h1>{title}</h1>
         <div style={{backgroundColor:'pink',fontWeight:900,color:'blue'}}>
            리액트를 배울려고합니다.
            <br/>
            <img src={penguin1} alt='logo' width="30px" height="30px"/>
            <img src="penguin2.gif" alt='logo' width="30px" height="30px"/>
            <img src={penguin3} alt='logo' width="30px" height="30px"/>
            <img src="data:image/png;base64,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" alt='logo' width="30px" height="30px"/>
           <br/>
           <br/>
           <br/>
           <br/>
           <br/>
           <br/>
           <br/>
         </div>
         <hr/>
         <Footer/>
         
    </div>
  );
}

export default App;
