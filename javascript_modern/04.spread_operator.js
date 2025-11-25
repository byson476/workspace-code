console.log('04.****Spread Syntex******');
/*
spread 연산자
 - 형태 : ...
*/

//배열병합
let fruitOne=['apple', 'pine apple','banana'];
let fruitTwo=['grape','peach'];
let fruitsAll=fruitOne.concat(fruitTwo);
console.log(">>배열병합:"+fruitsAll);
//배열복사
console.log(">>배열복사 fruitOne:"+fruitOne);
fruitTwo = fruitOne.slice();
console.log(">>배열복사 fruitTwo:"+fruitTwo);

fruitTwo = fruitOne.map((element)=>{
    if(element.endsWith('apple')){
        return element.toUpperCase();
    }
    return element;
});
console.log('배열 map함수:', fruitTwo);
/******** ES6 spread 연산자[배열복사]************/
fruitOne=['water melon','kiwi'];
console.log('배열복사(spread) fruitOne :',fruitOne);
fruitTwo=[...fruitOne,'orange','peach'];
console.log('배열복사(spread) fruitTwo :',fruitTwo);
/************ES6 spread 연산자[객체복사]**************/
let user1={
    userId:'guard',
    name:'김가드1',
    email:'guard1@gmail.com'
}
console.log("객체복사(spread) user1 :",user1);

let user2={
    ...user1,
    age:12
}
console.log("객체복사(spread) user2 :",user2);
let user3={
    ...user2,
    name:'제임스',
    age:34,
    address:'seoul'
}
console.log("객체복사(spread) user3 :",user3);