let state;//전역 상태저장소
export function useState(intialValue){
    if(state === undefined ){
        state=intialValue;
    }
    function setState(newValue){
        state=newValue;
         console.log('>> 1. function setState --> state 값변경:', state)
        console.log(">> 2. function setState --> component rendering");
    }

    return [state,setState];

}

export function useEffect(){}
export function useContext(){}
export function useCallBack(){}
export function useRef(){}
