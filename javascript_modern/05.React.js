let state;  // 전역 상태 저장소 (1개 상태만 지원)
export function useState(initialValue) {
   
    if (state === undefined) {
        state = initialValue;
    }
    function setState(newValue) {
        state = newValue;
        console.log('>> 1. function setState --> state 값변경:', state)
        console.log(">> 2. function setState --> component rendering");
    }
    return [state, setState];
}

export function useEffect() { }
export function useContext() { }
export function useCallBack() { }
export function useRef() { }


