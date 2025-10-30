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

//@WebServlet("/emp/modify.do")
public class EmpModifyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String empnoStr = req.getParameter("empno");
        Integer empno = null;
        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<style>\n" +
                "        a, a:visited{\n" +
                "            color: blue;\n" +
                "            text-decoration: none;\n" +
                "        }\n" +
                "    </style>");

        //String sql = "SELECT * FROM EMP WHERE empno=?";
        String sql="";
        String url = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";

        try {
            empno = Integer.parseInt(empnoStr);
            Class.forName("oracle.jdbc.OracleDriver"); //이 클래스 없으면 통신 못할게~

            try (Connection conn = DriverManager.getConnection(url, "scott", "tiger");
                 PreparedStatement ps = conn.prepareStatement(sql);) {
                ps.setInt(1, empno);
                try (ResultSet rs = ps.executeQuery();) {
                    if (rs.next()) {
                        out.println("<p>· 사번(EMPNO): " + rs.getInt("empno") + "</p>");
                        out.println("<p>· 이름(ENAME): " + rs.getString("ename") + "</p>");
                        out.println("<p>· 직책(JOB): " + rs.getObject("job") + "</p>");
                        out.println("<p>· 상사사번(MGR): " + rs.getObject("mgr") + "</p>");
                        out.println("<p>· 입사일(HIREDATE): " + rs.getObject("hiredate") + "</p>");
                        out.println("<p>· 급여(SAL): " + rs.getDouble("sal") + "</p>");
                        out.println("<p>· 커미션(COMM): " + rs.getObject("comm") + "</p>");
                        out.println("<p>· 부서번호(DEPTNO): " + rs.getInt("deptno") + "</p>");
                    } else {

                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (NumberFormatException e) { //empnoStr이 null이거나 수가 아닌 데이터를 잡아낼게!
            e.printStackTrace(); //로거 log4j ...?
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST); //400
            return; //doGet()함수 종료
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); //그냥 서버 오류. 500
            return;
        }
        //여기에 empno는 무조건 있음. 왜? return 안되고 여기로 넘어온거니께. 여기서는 자유~~ 아무고나 해~
    }
}
