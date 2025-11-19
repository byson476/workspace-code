/*
1. GET  	/guests       		: 방명록리스트  (모든데이타요청)
2. GET  	/guests/{guestNo}   : 방명록상세보기(guestNo 데이타를요청)
3. POST 	/guests  	  		: 방명록쓰기	(데이타추가)
4. PUT  	/guests/{guestNo} 	: 방명록수정    (guestNo 데이타를수정)
5. DELETE 	/guests/{guestNo}	: 방명록삭제	(guestNo 데이타를삭제)
 */
const BACKEND_SERVER='http://192.168.25.31:8080';

export const guestList=async()=>{
    const response =await fetch(`${BACKEND_SERVER}/guests`);
    const responseJsonObject = await response.json();
    return responseJsonObject;
};

export const guestView=async(guestNo)=>{
    const response =await fetch(`${BACKEND_SERVER}/guests/${guestNo}`,{
        method:'GET'
    });
    const responseJsonObject = await response.json();
    return responseJsonObject;
};
export const guestWriteAction=async(sendJsonObject)=>{
    const response =await fetch(`${BACKEND_SERVER}/guests`,{
        method:'POST',
        headers:{
            'Content-type':'application/json;charset=UTF-8'
        },
        body:JSON.stringify(sendJsonObject)
    });
    const responseJsonObject = await response.json();
    return responseJsonObject;
};

export const guestRemoveAction=async(guestNo)=>{
    const response =await fetch(`${BACKEND_SERVER}/guests/${guestNo}`,{
        method:'DELETE'
    });
    const responseJsonObject = await response.json();
    return responseJsonObject;
};

export const guestModifyAction=async(sendJsonObject)=>{
    const response =await fetch(`${BACKEND_SERVER}/guests/${sendJsonObject.guestNo}`,{
        method:'PUT',
        headers:{
            'Content-type':'application/json;charset=UTF-8'
        },
        body:JSON.stringify(sendJsonObject)
    });
    const responseJsonObject = await response.json();
    return responseJsonObject;
};
