console.log('03.****Destructuring Assignment******');
/*
객체 분할 대입 또는 비구조화 할당 (Destructuring Assignment) 
*/
console.log(`/*************객체분할대입****************/`);
const user = {
  name: "김경호",
  age: 38,
  address: "seoul",
};
let message1=`이름은 ${user.name} 이고 나이는 ${user.age} 이며 주소는 ${user.address} 입니다.`;
console.log('message1:'+message1);

/***객체 분할 대입*****/
let {name,age,address } = user;
let message2=`이름은 ${name} 이고 나이는 ${age} 이며 주소는 ${address} 입니다.`;
console.log('message2:'+message2);

function userPrint({name,age,address}){
  let message3=`이름은 ${name} 이고 나이는 ${age} 이며 주소는 ${address} 입니다.`;
  console.log('message3:'+message3);
}
userPrint(user);
/***객체 분할 대입시 변수명변경*****/
let {name:irum,age:nai,address:juso } = user;
let message4=`이름은 ${irum} 이고 나이는 ${nai} 이며 주소는 ${juso} 입니다.`;
console.log('message4:'+message4);
/*
배열분할대입
*/
console.log(`/*************배열분할대입****************/`);
const userArray = ["김경호", 27, "제주도"];
let message5=`이름은 ${userArray[0]} 이고 나이는 ${userArray[1]} 이며 주소는 ${userArray[2]} 입니다.`;
console.log('message5:'+message5);
let [a1,a2,a3]=userArray;
console.log(">>> 01.",a1,a2,a3);
let [b1,b2]=userArray;
console.log(">>> 02.",b1,b2);
let [c1,...c2]=userArray;
console.log(">>> 03.",c1,c2);








