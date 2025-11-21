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

    }else if(typeof arg=='object'){

    }

};
window.$=window.jQuery;

