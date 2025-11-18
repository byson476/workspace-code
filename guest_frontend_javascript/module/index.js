import {PI,add,minus,multiply} from "./math.js"
import * as hello from "./hello.js";

function module_test(){
    console.log("module_test");
    console.log(PI);
    console.log(add(1,2));
    console.log(minus(1,2));
    console.log(multiply(1,2));
    hello.sayBye();
    hello.sayHello();
    hello.sayMorning();
}
module_test();