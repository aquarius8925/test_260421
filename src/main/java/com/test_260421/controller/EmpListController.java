package com.test_260421.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.test_260421.dto.EmpDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/empList")
public class EmpListController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String driver = "oracle.jdbc.driver.OracleDriver";
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "scott";
        String pass = "tiger";

        List<EmpDTO> list = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        try {
            Class.forName(driver);
            Connection conn = DriverManager.getConnection(url, user, pass);
            String sql = "SELECT * FROM emp";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                EmpDTO dto = new EmpDTO();
                dto.setEmpno(rs.getInt("empno"));
                dto.setEname(rs.getString("ename"));
                dto.setJob(rs.getString("job"));
                
                int mgr = rs.getInt("mgr");
                dto.setMgr(rs.wasNull() ? null : mgr);
                
                dto.setHiredate(sdf.format(rs.getTimestamp("hiredate")));
                dto.setSal(rs.getDouble("sal"));
                
                int comm = rs.getInt("comm");
                dto.setComm(rs.wasNull() ? null : comm);
                
                dto.setDeptno(rs.getInt("deptno"));
                list.add(dto);
            }
            rs.close(); 
            pstmt.close(); 
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("empList", list);
        request.getRequestDispatcher("/empList.jsp").forward(request, response);
    }
}