import { useState, useEffect, useRef, useContext } from "./05.React.js";

/*************************react useState hook 사용*****************/
console.log('----------------component update----------------');
console.log('let [count, setCount] = useState(0);');
let [count, setCount] = useState(0);
console.log("count = ", count);
console.log('setCount(1);')
setCount(count + 1);

console.log('----------------component update----------------');
console.log('let [count, setCount] = useState(0);');
[count, setCount] = useState(0);
console.log("count=", count);
console.log('setCount(2);')
setCount(count + 1);

console.log('----------------component update----------------');
console.log('let [count, setCount] = useState(0);');
[count, setCount] = useState(0);
console.log("count=", count);
console.log('setCount(3);')
setCount(count + 1);

