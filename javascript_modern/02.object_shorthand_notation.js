/*
자바스트립트의 Object Shorthand Notation(객체단축표기법)
*/
console.log("02.*****Object Shorthand Notation******");

/*
1.기본문법
*/
const name = "kim";
const age = 25;
//일반객체표현
const person1={
    name:name,
    age:age
}
console.log("person1 >>",person1);
//단축표기법
const person2={
    name,
    age
}
console.log("person2 >>",person2);
/*
2.함수도 단축가능
*/
const person3={
    name:'kim',
    age:34,
    greet:function(){
        console.log(">> person3.greet()");
    },
    sayHi:function(){
        console.log(">> person3.sayHi()");
    }
}


/*
3.객체리터럴안에서 계산된프로퍼티(Computed Property Name)
*/
