window.jQuery=function(arg){
    if(typeof arg ==='string'){
        //css selector 문자열
        let elementNodeList= document.querySelectorAll(arg);
        let jqueryWrapperObject={
            elementNodeList:elementNodeList,
            css:function(propertyName,propetyValue){
                for(let i=0;i<this.elementNodeList.length;i++){
                    this.elementNodeList[i].style.cssText+=
                        `${propertyName}:${propetyValue}`;
                }
                return this;
            },
            text:function(textArg){
                if(textArg!=undefined){
                    //set text
                    for(let i=0;i<this.elementNodeList.length;i++){
                        elementNodeList[i].innerHTML=textArg;
                    }
                    return this;
                }else{
                    //get text
                    let returnText='';
                    for(let i=0;i<this.elementNodeList.length;i++){
                        returnText+=this.elementNodeList[i].innerHTML;
                    }
                    return returnText;
                }
            }


        }
        return jqueryWrapperObject;
    }else if(typeof arg==='function'){
        /*
        함수일경우에는 인자로 대입된함수를
        window.onload 이벤트에 등록
        */
       window.addEventListener('load',arg);
    }else if(typeof arg=='object'){
        /* document,window,element */
         let elementNodeList= [arg];
        let jqueryWrapperObject={
            elementNodeList:elementNodeList,
            css:function(propertyName,propetyValue){
                for(let i=0;i<this.elementNodeList.length;i++){
                    this.elementNodeList[i].style.cssText+=
                        `${propertyName}:${propetyValue}`;
                }
                return this;
            },
            text:function(textArg){
                if(textArg!=undefined){
                    //set text
                    for(let i=0;i<this.elementNodeList.length;i++){
                        elementNodeList[i].innerHTML=textArg;
                    }
                    return this;
                }else{
                    //get text
                    let returnText='';
                    for(let i=0;i<this.elementNodeList.length;i++){
                        returnText+=this.elementNodeList[i].innerHTML;
                    }
                    return returnText;
                }
            }


        }
        return jqueryWrapperObject;
    }

};
window.$=window.jQuery;
/********jQuery global function *********/
$.each=function(array,funcArg){
    for(let i=0;i<array.length;i++){
        funcArg(array[i],i);
    }
}
