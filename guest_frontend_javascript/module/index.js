import {PI,add,minus,multiply} from "./math.js"
import * as hello from "./hello.js";
import HomePage from  "./HomePage.js";
import HP,{test} from  "./HomePage.js";
function module_test(){
    console.log("module_test");
    console.log(PI);
    console.log(add(1,2));
    console.log(sub(1,2));
    console.log(multiply(1,2));
    hello.sayBye();
    hello.sayHello();
    hello.sayMorning();
   

}
module_test();