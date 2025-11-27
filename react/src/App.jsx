
import './App.css'
import Footer from './layout/Footer'
import Header from './layout/Header'
import ContentJSX from './page/ContentJSX'

function App() {
  

  return (
    <div>
     <Header/>
    {/* content start */}
    <ContentJSX/>
    {/* content end   */}
     <Footer/>
    </div>
  )
}

export default App
