✔ 서비스 시작
start nginx  

✔ 서비스 종료
nginx -s stop


✔ Nginx 설정문법 검사
nginx -t

✔ 설정 Reload (다운타임 없이 적용)
nginx -s reload


nginx -t && nginx -s reload