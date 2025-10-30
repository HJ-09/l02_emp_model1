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

@WebServlet("/dept/detail.do")
public class DeptDetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String deptnoStr=req.getParameter("deptno");
        try {
            int deptno = Integer.parseInt(deptnoStr);

            String sql="SELECT * FROM DEPT WHERE deptno=?";

            String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";

            Class.forName("oracle.jdbc.OracleDriver"); //오라클 쓸 수 있게 해줌

            //DB랑 연결할게~
            try (Connection conn= DriverManager.getConnection(url,"scott","tiger");
                 PreparedStatement ps=conn.prepareStatement(sql);){
                ps.setInt(1, deptno); //얘는 존재가 뭐지??? ⇒ ⇒ ⇒ PreparedStatement 때문에 있는것^^..

                try (ResultSet rs=ps.executeQuery();){
                        resp.setContentType("text/html;charset=UTF-8");
                        resp.setCharacterEncoding("UTF-8");
                        PrintWriter out=resp.getWriter();
                        out.println("<style>\n" +
                                "        a, a:visited{\n" +
                                "            color: blue;\n" +
                                "            text-decoration: none;\n" +
                                "        }\n" +
                                "    </style>");
                        out.println("<h1>부서 상세 페이지</h1>");
                        out.println("<hr>");
                    if (rs.next()) {
                        out.println("<p>· 부서번호(DEPTNO): "+rs.getInt("deptno")+"</p>");
                        out.println("<p>· 부서이름(DNAME): "+rs.getString("dname")+"</p>");
                        out.println("<p>· 부서지역(LOC): "+rs.getString("loc")+"</p>");

                        //out.println("<p><a href='../emp/list_deptno.do?deptno="+rs.getInt("deptno")+"'>사원 목록</a></p>");
                        out.println("<button><a href='../emp/list_deptno.do?deptno="+rs.getInt("deptno")+"'>사원 목록</a></button>");

                    }else {
                        out.println("<p>조회할 수 없음</p>");
                        out.println("<p><a href='./list.do'>부서 리스트</a></p>");
                    }
                }
            }
        }catch (NumberFormatException e){
            e.printStackTrace();
            resp.sendError(400);
        }catch (Exception e){
            resp.sendError(500);

        }
    }
}
