package com.smu.l02_emp_model1.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/emp/list_deptno.do")
public class EmpListByDeptnoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String deptnoStr=req.getParameter("deptno");
        Integer deptno=null;
        try {
            deptno = Integer.parseInt(deptnoStr);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST); //400을 상수로 표현한 것.
            return; //오류가 있으면 끝내기
        }
        resp.setContentType("text/html;charset=UTF-8");
        req.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<style>\n" +
                "        a, a:visited{\n" +
                "            color: blue;\n" +
                "            text-decoration: none;\n" +
                "        }\n" +
                "    </style>");
        out.println("<h1>부서유저리스트 model1<h1>");
        out.println("<hr>");
        out.println("<table border='1'>");
        out.println("<tr><th>사번</th><th>이름</th><th>직책</th><th>입사일</th><th>급여</th><th>부서번호</th></tr>");

        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) { //class(라이브러리)가 없음.
            e.printStackTrace();
            resp.sendError(500);
        }
        String sql = "SELECT * FROM EMP WHERE DEPTNO=? ORDER BY EMPNO desc";
        try (Connection conn= DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/XEPDB1","scott","tiger")){
            try (PreparedStatement ps=conn.prepareStatement(sql);){
                ps.setInt(1,deptno);
                ResultSet rs=ps.executeQuery();
                while(rs.next()){
                    out.println("<tr>");
                    out.println("<td>"+rs.getInt("empno")+"</td>");
                    out.println("<td>"+rs.getString("ename")+"</td>");
                    out.println("<td>"+rs.getString("job")+"</td>");
                    out.println("<td>"+rs.getString("hiredate")+"</td>"); //oracle이랑 뭐랑.. hiredate가 어쩐다고..ㅠㅠ?
                    out.println("<td>"+rs.getDouble("sal")+"</td>");
                    out.println("<td>"+rs.getInt("deptno")+"</td>");
                    // /emp/list.do ⇒ /emp/detail.do?empno=...
                    //out.println("<td><a href='./detail.do?empno="+rs.getInt("empno")+"'>상 세</a></td>");
                    out.println("</tr>");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
            resp.sendError(500); //서버오류라고 클라이언트(브라우저)에게 알려주기~ 매우 친절~
        }
        out.println("</table>");
    }
}
