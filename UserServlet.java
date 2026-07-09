package com.example.web;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/user")
public class UserServlet1 extends HttpServlet {

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/appdb",
                "root",
                "password"
        );
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM users WHERE id = '" +
                request.getParameter("id") +
                "'"
            );

            while (rs.next()) {
                response.getWriter().println(
                        rs.getString("username"));
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void doPost(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {
        // TODO: Implement POST logic
        response.getWriter().println("POST request received");
    }

    private void doPut(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {
        // TODO: Implement PUT logic
        response.getWriter().println("PUT request received");
    }
}
