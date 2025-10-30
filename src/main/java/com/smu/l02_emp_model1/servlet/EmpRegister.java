package com.smu.l02_emp_model1.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;

@WebServlet("/emp/register.do")
public class EmpRegister extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String sql="INSERT INTO EMP (EMPNO, ENAME, JOB, MGR, HIREDATE, SAL, COMM, DEPTNO) VALUES(?,?,?,?,?,?,?,?)";
        String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
        String user="scott";
        String pw="tiger";

        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        String empnoStr=request.getParameter("empno");
        String ename=request.getParameter("ename");
        String job=request.getParameter("job");
        String mgrStr=request.getParameter("mgr");
        String hiredateStr=request.getParameter("hiredate");
        String salStr=request.getParameter("sal");
        String commStr=request.getParameter("comm");
        String deptnoStr=request.getParameter("deptno");

        empnoStr=(empnoStr.isBlank())?null:empnoStr;
        ename=(ename.isBlank())?null:ename;
        job=(job.isBlank())?null:job;
        mgrStr=(mgrStr.isBlank())?null:mgrStr;
        hiredateStr=(hiredateStr.isBlank())?null:hiredateStr;
        salStr=(salStr.isBlank())?null:salStr;
        commStr=(commStr.isBlank())?null:commStr;
        deptnoStr=(deptnoStr.isBlank())?null:deptnoStr;

        Integer empno=null;
        Integer deptno=null;
        Double sal=null;
        Double comm=null;
        Integer mgr=null;
        java.sql.Date hiredate=null;

        try {
            if (empnoStr==null || ename==null) throw new IllegalArgumentException("사번과 이름은 필수입니다.");
            empno = Integer.parseInt(empnoStr);
            if (deptnoStr!=null) deptno = Integer.parseInt(deptnoStr);
            if (salStr!=null) sal = Double.parseDouble(salStr);
            if (commStr!=null) comm = Double.parseDouble(commStr);
            if (mgrStr!=null) mgr=Integer.parseInt(mgrStr);
            if (hiredateStr!=null) hiredate = java.sql.Date.valueOf(hiredateStr);

            Class.forName("oracle.jdbc.OracleDriver");

        }catch (Exception e){
            e.printStackTrace();
            response.sendError(400);
            return;
        }


        try (Connection conn= DriverManager.getConnection(url,user,pw);
             PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,empno);
            ps.setString(2,ename);
            ps.setString(3,job);
            ps.setObject(4,mgr);
            ps.setDate(5,hiredate);
            ps.setObject(6,sal);
            ps.setObject(7,comm);
            ps.setObject(8,deptno);

            int register=ps.executeUpdate();

            if (register>0){ //성공하면 상세로 이동 레츠고
                //response.getWriter().println("성 공 !"); //확인했으니 사용끝
                response.sendRedirect("./detail.do?empno="+empno);
            }else { //실패하면 사원ㄹㅣ스트로 이동 레츠고
                //response.getWriter().println("실 패 ㅠ");
                response.sendRedirect("../emp_register.jsp");
            }

        } catch (Exception e){
            e.printStackTrace();
//            response.sendError(500);
            response.sendRedirect("../emp_register.jsp");

        }
    }
}
