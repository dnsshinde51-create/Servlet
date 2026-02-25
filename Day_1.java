package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/submit")
public class Day_1 extends HttpServlet  {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String gender = request.getParameter("gender");
        String message = request.getParameter("message");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // 1️⃣ Load Driver (Optional for new versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ practice_1",
                    "root",
                    "root"
            );

            // 3️⃣ Create SQL Query
            String query = "INSERT INTO contact(fullname,email,phone,gender,message) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, gender);
            ps.setString(5, message);

            // 4️⃣ Execute Query
            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h2>Data Saved Successfully!</h2>");
            } else {
                out.println("<h2>Error Saving Data</h2>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}