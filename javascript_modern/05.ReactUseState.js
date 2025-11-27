import {useState,useEffect,useRef,useCallBack,useContext } from "./05.React.js"
/**********************React useState hook사용************************* */
console.log('-------------------component update---------------');
let [count,setCount] = useState(0);
console.log("count = "+ count);
setCount(count+1);

console.log('-------------------component update---------------');
[count,setCount] = useState(0);
console.log("count = "+ count);
setCount(count+1);

console.log('-------------------component update---------------');
[count,setCount] = useState(0);
console.log("count = "+ count);
setCount(count+1);