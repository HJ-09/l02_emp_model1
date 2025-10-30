package com.smu.l02_emp_model1.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/emp/detail.do")
public class EmpDetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //서블릿에서 제일 먼저 해야할 일이 무엇이게~?~? ⇒ ⇒ ⇒ 파 라 미 터 처 리 ! ! !
        String empnoStr = req.getParameter("empno");
        //empno가 없다는 것은 요청을 잘못했다는 의미(코드 400번대)
        try {
            int empno = Integer.parseInt(empnoStr);
            String sql="SELECT * FROM EMP WHERE empno=? "; //해킹이슈가 있을 수 있으니 물음표
            String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
            String user="scott";
            String pw="tiger";
            Class.forName("oracle.jdbc.OracleDriver");
            try (Connection conn= DriverManager.getConnection(url,user,pw);
                 PreparedStatement ps=conn.prepareStatement(sql);){
                ps.setInt(1,empno);
                try(ResultSet rs=ps.executeQuery();) {
                    resp.setContentType("text/html;charset=utf-8");
                    resp.setCharacterEncoding("utf-8");
                    PrintWriter out = resp.getWriter();
                    out.println("<style>\n" +
                            "        a, a:visited{\n" +
                            "            color: blue;\n" +
                            "            text-decoration: none;\n" +
                            "        }\n" +
                            "    </style>");
                    out.println("<h1>사원 상세 페이지</h1>");
                    out.println("<hr>");
                    if(rs.next()) { //상세내역 출력

                        out.println("<p>· 사번(EMPNO): "+rs.getInt("empno")+"</p>");
                        out.println("<p>· 이름(ENAME): "+rs.getString("ename")+"</p>");
                        out.println("<p>· 직책(JOB): "+rs.getObject("job")+"</p>");
                        out.println("<p>· 상사사번(MGR): "+rs.getObject("mgr")+"</p>");
                        out.println("<p>· 입사일(HIREDATE): "+rs.getObject("hiredate")+"</p>");
                        out.println("<p>· 급여(SAL): "+rs.getDouble("sal")+"</p>");
                        out.println("<p>· 커미션(COMM): "+rs.getObject("comm")+"</p>");
                        out.println("<p>· 부서번호(DEPTNO): "+rs.getInt("deptno")+"</p>");

                        //사원수정 페이지 만들기
                        out.println("<button><a href='./modify.do?empno="+rs.getInt("empno")+"'>사원 수정</a></button>"); //상세와 똑같은데 html만 form
                                                //└─ 상대경로. 현재(user/detail.do)에서 user는 바꾸지 않고 detail에서 modify만 바꿀고야!

                    }else{ //상세내역 없으면?
                        out.println("<p>데이터 없음(이미 삭제된 사원)</p>");
                        out.println("<p><a href='./list.do'>사원 리스트</a></p>");
                    }
                }
            }catch (SQLException e){
                e.printStackTrace();
            }

        }catch (NumberFormatException e){ //우리가 원하는 파라미터가 아니야 오류를 잡아줄래~?
            e.printStackTrace();
            resp.sendError(400);
        }catch (Exception e){
            e.printStackTrace();
            resp.sendError(500); //서버오류. 순전히 개발자 잘못(서버문제)
        }



    }
}
