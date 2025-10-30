<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>

    <style>
        a, a:visited{
            color: blue;
            text-decoration: none;
        }
    </style>
</head>
<body>
    <h1>사원 관리 웹 앱 (MODEL1)</h1>
    <p>요청처리(Controller)와 DB접속(Model)과 view렌더링(View)이 한 페이지에 존재함. → 재사용불가. 객체지향언어 아님. php?</p>

    <hr>
    <h2>사원 리스트</h2>
    <p><a href="./emp/list.do">사원 리스트 조회</a></p>
    <hr>
    <h2>사원 등록</h2>
    <button style="font-size:15px"><a href="emp_register.jsp">⮑ 등록</a></button>

    <hr>
    <h2>부서 리스트(과제)</h2>
    <p><a href="./dept/list.do">부서 리스트 조회(부서번호 기준 오름차순 정렬)</a></p>

</body>
</html>