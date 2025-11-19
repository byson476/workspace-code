import {PI,add as plus,minus as sub,multiply} from "./math.js"
import * as hello from "./hello.js";
import  HP from "./HomePage.js";
import  HomePage,{AboutPage} from "./HomePage.js";
function module_test(){
    console.log("module_test");
    console.log(PI);
    console.log(plus(1,2));
    console.log(sub(1,2));
    console.log(multiply(1,2));
    hello.sayBye();
    hello.sayHello();
    hello.sayMorning();
    console.log(HomePage());
    console.log(HP());
    console.log(AboutPage());
   

}
module_test();