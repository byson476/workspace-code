/****************************************
<<<<<<<< sys계정으로 접속 >>>>>>>>>>
*****************************************/

--XE 21c 버젼에서 계정이름 간편하게 기존방법대로생성
alter session set "_ORACLE_SCRIPT"=true;

--현재유저보기
show user;

--유저생성
create user jpa identified by jpa;

--권한부여
grant connect,resource,unlimited tablespace to jpa;