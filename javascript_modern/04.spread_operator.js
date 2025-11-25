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
