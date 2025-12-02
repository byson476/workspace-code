import React, { useContext } from 'react'
import { Link } from 'react-router-dom'
import { UserGlobalCommonContext } from "../App"
import * as userApi from "../api/userApi";
function Navigation() {
    const [loginStatus, setLoginStatus] = useContext(UserGlobalCommonContext);
    console.log(">>> Navigation.jsx update");
    console.log(">>> Navigation.jsx loginStatus:", loginStatus);
    const userLogoutAction=async()=>{
        const responseJsonObject = await userApi.userLogoutAction();
        setLoginStatus({
            isLogin:false,
            loginUser:{}
        });
    }
    return (
        <div id="navigation">
            <p>
                <strong>메뉴</strong>
            </p>
            <ul>
                {!loginStatus.isLogin ?
                    (
                        <>
                            {/* 로그인전 start*/}
                            <li>
                                <Link to={"/user_login_form"}>로그인</Link>
                            </li>
                            <li>
                                <Link to={"/user_write_form"}>회원가입</Link>
                            </li>
                            {/* 로그인전 end */}
                        </>
                    ) : (
                        <>
                            {/*로그인후 start */}
                            <li>
                                <Link to={``}>{loginStatus.loginUser.name} 님</Link>
                            </li>
                            <li>
                                <Link to={`/user_view/${loginStatus.loginUser.userId}`}>내정보</Link>
                            </li>
                            <li>
                                <Link to={``} onClick={userLogoutAction}>로그아웃</Link>
                            </li>
                            {/*로그인후 end */}
                        </>
                    )
                }
                <li>
                    <a href="http://localhost:8080/swagger-ui/index.html">swagger</a>
                </li>
            </ul>
        </div >
    )
}

export default Navigation
