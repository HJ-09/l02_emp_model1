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
import java.time.LocalDate;

@WebServlet("/emp/modify.do")
public class EmpModifyServletT extends HttpServlet {

    //doPost는 양식제출 때문에 만든거임뮤
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //파라미터처리 먼저 ^-^
        String empnoStr = req.getParameter("empno"); //Str 붙은거는 문자열이 아니거나 나중에 바뀔 칭구들
        String ename = req.getParameter("ename");
        String job = req.getParameter("job");
        String mgrStr = req.getParameter("mgr");
        String deptnoStr = req.getParameter("deptno");
        String salStr= req.getParameter("sal");
        String commStr= req.getParameter("comm");
        String hiredateStr = req.getParameter("hiredate");

        //"", " " 검사. null로 처리할게~
        empnoStr=(empnoStr.isBlank())?null:empnoStr;
        ename=(ename.isBlank())?null:ename;
        job=(job.isBlank())?null:job;
        mgrStr=((mgrStr.isBlank())?null:mgrStr);
        deptnoStr=(deptnoStr.isBlank())?null:deptnoStr;
        salStr=((salStr.isBlank())?null:salStr);
        commStr=(commStr.isBlank())?null:commStr;
        hiredateStr=(hiredateStr.isBlank())?null:hiredateStr;

        //형변환 갈게~
        Integer empno=null;
        Integer deptno=null;
        Double sal=null;
        Double comm=null;
        java.sql.Date hiredate=null;
        Integer mgr=null;

        try {
            if (empnoStr==null || ename==null) throw new IllegalArgumentException("사번과 이름을 정확히 작성해주세요.");
            empno = Integer.parseInt(empnoStr); //empno 형변환 레츠고~
            if (deptnoStr!=null) deptno = Integer.parseInt(deptnoStr);
            if (salStr!=null) sal = Double.parseDouble(salStr);
            if (commStr!=null) comm = Double.parseDouble(commStr);
            if (mgrStr!=null) mgr=Integer.parseInt(mgrStr);
            if (hiredateStr!=null) hiredate = java.sql.Date.valueOf(hiredateStr);
        }catch (Exception e){ //와야할 파라미터가 안 왔눈뎅?
            e.printStackTrace();
            resp.sendError(400);
            return;
        }
        String sql="UPDATE EMP SET ENAME=?,SAL=?,COMM=?,JOB=?,DEPTNO=?,HIREDATE=?,MGR=? WHERE empno=?";
        String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
        String user="scott";
        String pw="tiger";
        try(Connection conn=DriverManager.getConnection(url,user,pw);
            PreparedStatement ps=conn.prepareStatement(sql);){
            ps.setString(1, ename);
            ps.setObject(2, sal);
            ps.setObject(3, comm);
            ps.setString(4, job);
            ps.setObject(5, deptno);
            ps.setObject(6, hiredate);
            ps.setObject(7, mgr);
            ps.setInt(8, empno);

            int update=ps.executeUpdate();

            if (update>0){ //성공하면 상세로 이동 레츠고
//                resp.getWriter().println("성 공 !"); //확인했으니 사용끝
                resp.sendRedirect("./detail.do?empno="+empno);
            }else { //실패하면 사원ㄹㅣ스트로 이동 레츠고
//                resp.getWriter().println("실 패 ㅠ");
                resp.sendRedirect("./list.do");
            }
        }catch (Exception e){
            e.printStackTrace();
            resp.sendError(500);
            //수정 중 서버오류
            //① 서버오류 500 띄우기
            //② 수정페이지로 이동 → 서버에 문제 있으니 다시 시도하셈요~
            return;
        }
    }




    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setCharacterEncoding("UTF-8"); //여기에서 !
        String empnoStr = req.getParameter("empno");
        Integer empno = null;

        try {
            empno = Integer.parseInt(empnoStr);
            Class.forName("oracle.jdbc.OracleDriver"); //이 클래스 없으면 통신 못할게~


        } catch (NumberFormatException e) { //empnoStr이 null이거나 수가 아닌 데이터를 잡아낼게!
            e.printStackTrace(); //로거 log4j ...?
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST); //400
            return; //doGet()함수 종료
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); //그냥 서버 오류. 500
            return;
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
//        req.setCharacterEncoding("UTF-8"); //쿼리스트링 인코딩 양식데이터나 한글 깨질 때 사용. 그래서 파라미터 받기 전에 적어야 함.
        PrintWriter out = resp.getWriter();
        out.println("<h1>사원 수정 양식</h1>");
        out.println("<hr>");
        out.println("<form action='./modify.do' method='post'>");

        out.println("<style>\n" +
                "        a, a:visited{\n" +
                "            color: blue;\n" +
                "            text-decoration: none;\n" +
                "        }\n" +
                "    </style>");

        String sql="SELECT * FROM EMP WHERE empno=?";
        String url = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";
        String user="scott";
        String pw="tiger";

        try (Connection conn = DriverManager.getConnection(url, user,pw);
             PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setInt(1, empno);

            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    String ename=rs.getString("ename");
                    String job=rs.getString("job");
                    Object comm=rs.getObject("comm");
                    Object sal=rs.getObject("sal");
                    Object deptno=rs.getObject("deptno");
                    Object mgr=rs.getObject("mgr");
                    java.sql.Date hiredate=rs.getDate("hiredate");
                    String hiredateStr=(hiredate!=null) ? hiredate.toLocalDate().toString():""; //이쁘게 출력하려공

                    out.println("<p><label> 사번 :  <input name='empno' value='"+empno+"' readOnly style='color:gray'></label></p>");
                                                    //readOnly랑 disabled랑 비슷하지만, readOnly는 파라미터가 넘어가고 disabled는 파라미터가 안 넘어갈 때도 있음!
                    out.println("<p><label> 이름 :  <input name='ename' value='"+ename+"'></label></p>");
                    out.println("<p><label> 직책 :  <input name='job' value='"+(job!=null? job:"")+"'></label></p>");
                    out.println("<p><label> 상사 :  <input name='mgr' value='"+(mgr!=null? mgr:"")+"'></label></p>");
                    out.println("<p><label> 급여 :  <input name='sal' value='"+(sal!=null? sal:"")+"'></label></p>");
                    out.println("<p><label> 커미션 :  <input name='comm' value='"+(comm!=null? comm:"")+"'></label></p>");
                    out.println("<p><label> 입사일 :  <input name='hiredate' value='"+hiredateStr+"' type='date'></label></p>");
                    //Date value 규칙이 있음. 년-월-일 ⇒ 2025-1-1(x) 2025-01-01(o)
                    out.println("<p><label> 부서번호 :  <input name='deptno' value='"+(deptno!=null?deptno:"")+"'></label></p>");

                    out.println("<p>");
                    out.println("<button type='button' onclick='history.back()'>뒤로가기</button>");
//                    out.println("<button type='button' onclick='location.href=`./remove.do?empno="+empno+"`'>삭제</button>"); //이렇게 쓸 수 있지만 권장하지 않음.
                    //a태그 권장. 왜냐면, 버튼으로 a태그를 대신하면 검색엔진 봇이 사이트 구조 파악을 못햄.. a태그가 웹앱의 네비 역할이기 때문에 a태그 권장~~
                    out.println("<button><a href='./remove.do?empno="+empno+"' style='color:red'>삭제</a></button>");
                    out.println("<button type='reset'>초기화</button>"); //form.reset()
                    out.println("<button type='submit' style='color:blue'>제출(수정)</button>");
                    out.println("</p>");

                } else {
                    out.println("<h2>해당하는 사원이 없습니다.</h2>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }
        out.println("</form>");
    }
}
