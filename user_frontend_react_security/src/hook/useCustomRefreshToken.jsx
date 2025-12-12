
const useRefreshToken = () => {
    const memberCookie = JSON.parse(getCookie("member"));
    console.log(memberCookie);
    console.log(memberCookie.accessToken);
    console.log(memberCookie.refreshToken);

    const result = (async () => await refreshJWT(memberCookie.accessToken, memberCookie.refreshToken))();
    console.log("refreshJWT RESULT", result)
    memberCookie.accessToken = result.accessToken
    memberCookie.refreshToken = result.refreshToken
    setCookie("member", JSON.stringify(memberCookie), 1)
    alert(responseJsonObject.message);
    window.location.href = "/";
}         

export default useRefreshToken;