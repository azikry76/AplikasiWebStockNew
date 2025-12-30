package controller;

import model.AdminModel;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // VALIDASI INPUT
        if (username == null || password == null
                || username.isEmpty() || password.isEmpty()) {
            response.sendRedirect("index.jsp?error=empty");
            return;
        }

        AdminModel admin = new AdminModel();

        if (admin.loginAdmin(username, password)) {

            // LOGIN BERHASIL
            HttpSession session = request.getSession(true);
            session.setAttribute("userName", username);
            session.setAttribute("role", "admin");

            response.sendRedirect("index.jsp");

        } else {
            // LOGIN GAGAL
            response.sendRedirect("index.jsp?error=login");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Arahkan GET ke halaman login
        response.sendRedirect("index.jsp");
    }
}
