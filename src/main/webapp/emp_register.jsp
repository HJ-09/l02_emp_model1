<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.DriverManager" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.Date" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>사원등록</title>
</head>
<body>
    <h2>사원등록페이지</h2>
    <hr>

    <form action="./emp/register.do" method="post">
        <p><label> · 사번 : <input name="empno" value=""></label></p>
        <p><label> · 이름 : <input name="ename" value=""></label></p>
        <p><label> · 직책 : <input name="job" value=""></label></p>
        <p><label> · 입사일 : <input type="date" name="hiredate" value=""></label></p>
        <p><label> · 상사 : <input name="mgr" value=""></label></p>
        <p><label> · 급여 : <input name="sal" value=""></label></p>
        <p><label> · 커미션 : <input name="comm" value=""></label></p>
        <p><label> · 부서번호 : <input name="deptno" value=""></label></p>

        <button type="submit" onclick="history.forward()">등 록</button>
        <button type="button" onclick="history.back()">취 소</button>
        <a href="./index.jsp">홈으로</a>
    </form>

</body>
</html>
