package com.hospital.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import com.hospital.util.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error", "Please enter email and password.");
            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        String sql =
            "SELECT u.password_hash " +
            "FROM users u " +
            "JOIN roles r ON u.role_id = r.role_id " +
            "WHERE u.email = ? " +
            "AND u.status = 'ACTIVE' " +
            "AND r.role_name = 'ADMIN'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email.trim());

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    String storedHash = resultSet.getString("password_hash");

                    if (storedHash != null
                            && BCrypt.checkpw(password, storedHash)) {

                        HttpSession oldSession =
                                request.getSession(false);

                        if (oldSession != null) {
                            oldSession.invalidate();
                        }

                        HttpSession session = request.getSession(true);

                        session.setAttribute("username", email.trim());
                        session.setAttribute("role", "ADMIN");
                        session.setAttribute(
                                "csrf", UUID.randomUUID().toString());

                        session.setMaxInactiveInterval(1800);

                        response.sendRedirect(
                                request.getContextPath() + "/dashboard");

                        return;
                    }
                }
            }

        } catch (SQLException e) {

            throw new ServletException(
                    "Database error during login.", e);
        }

        request.setAttribute("error", "Invalid email or password.");
        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }
}