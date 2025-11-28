
import './App.css'
import Footer from './layout/Footer'
import Header from './layout/Header'
import ContentChild from './page/ContentChild'
import ContentEvent from './page/ContentEvent'
import ContentJSX from './page/ContentJSX'
import ContentParent from './page/ContentParent'
import ContentProps from './page/ContentProps'
import ContentUseRef from './page/ContentUseRef'
import ContentUseState from './page/ContentUseState'
import ContentUseStateForm1 from './page/ContentUseStateForm1'
import ContentUseStateForm2 from './page/ContentUseStateForm2'

function App() {
  const id='guard';
  const name='김가드';
  const adderss='서울시민';
  const phone=["001-345-9090","098-908-0923","920-876-0818"];

  let user={
    id:'guard1',
    name:'김가드1',
    address:'서울시민1',
    phone:['000-111-2222','222-888-9999']
  }


  return (
    <div>
     <Header/>
    {/* content start */}
    <ContentJSX/>
    <hr/>
    <ContentEvent/>
    <hr/>
    <ContentProps id={id} 
                  name={name} 
                  address={adderss} 
                  phone={phone}/>
     <ContentProps id={user.id} 
                  name={user.name} 
                  address={user.adderss} 
                  phone={user.phone}/>
     <ContentParent >
        <ContentChild name="첫째" age="34"/>
        <ContentChild name="둘째" age="32"/>
        {ContentChild({name:'셋째',age:30})}
    </ContentParent>
    <ContentUseState/> 
    <hr/>
    <ContentUseStateForm1/>           
    <hr/>
    <ContentUseStateForm2/>           
    <hr/>
    <ContentUseRef/>           
    {/* content end   */}
     <Footer/>
    </div>
  )
}

export default App
