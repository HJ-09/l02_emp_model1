package com.smu.l02_emp_model1.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/dept/list.do")
public class DeptListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<style>\n" +
                "        a, a:visited{\n" +
                "            color: blue;\n" +
                "            text-decoration: none;\n" +
                "        }\n" +
                "    </style>");
        out.println("<h1>부서 리스트</h1>");
        out.println("<hr>");
        out.println("<table border='1'>");
        out.println("<tr><th>부서번호</th><th>부서이름</th><th>지 역</th><th>상 세</th></tr>");


        String sql="SELECT * FROM DEPT ORDER BY DEPTNO";
        String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
            resp.sendError(500);
        }

        try (Connection conn= DriverManager.getConnection(url,"scott","tiger")){
            try (PreparedStatement ps=conn.prepareStatement(sql);
                 ResultSet rs=ps.executeQuery();){
                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>"+rs.getInt("deptno")+"</td>");
                    out.println("<td>"+rs.getString("dname")+"</td>");
                    out.println("<td>"+rs.getString("loc")+"</td>");
                    //상세페이지 붙일게~
                    out.println("<td><a href='./detail.do?deptno="+rs.getInt("deptno")+"'>부서상세</a></td>");
                    out.println("</tr>");
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            resp.sendError(500);
        }
    }
}
