console.log('*****01.arrow function******');
/*
화살표함수
*/
function func1(value){
    return ">>>"+value;
}
console.log(func1('func1입니다'));

const func2=(value)=>{
    return ">>>"+value;
}
console.log(func2('func2입니다'));
/*화살표함수 생략표기법*/
/*
- 인수가 1개 일때 소괄호생략가능
- 1행으로 반환할때 {},return생략
*/
const func3=value=>">>>"+value;
console.log(func3('func3입니다'));
/*
- 인수가 2개 이상일때 소괄호생략불가능
*/


/*
return문 생략
1행으로 반환할때 {},return생략
*/


/****객체반환***/




//()를 이용해 한행으로 모으기


