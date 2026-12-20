package com.sms.servlet;

import com.sms.dao.AdminDao;
import com.sms.dao.StudentDao;
import com.sms.model.Admin;
import com.sms.model.Student;
import com.sms.util.PasswordUtil;
import com.sms.util.ValidationUtil;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Plain Java Servlet that handles login for BOTH admin and student.
 * GET  /login -> shows the login page
 * POST /login -> checks credentials, creates the HttpSession, redirects to the dashboard
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String role = req.getParameter("role");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (role == null || ValidationUtil.isBlank(username) || ValidationUtil.isBlank(password)) {
            showError(req, resp, "Please enter username and password.");
            return;
        }

        // The servlet is not managed by Spring, so we ask Spring's container for the DAO beans.
        WebApplicationContext ctx = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
        String hash = PasswordUtil.hash(password);

        if ("ADMIN".equals(role)) {
            AdminDao adminDao = ctx.getBean(AdminDao.class);
            Admin admin = adminDao.findByUsername(username);
            if (admin != null && admin.getPasswordHash().equals(hash)) {
                startSession(req, admin.getId(), admin.getUsername(), "ADMIN");
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
                return;
            }
        } else if ("STUDENT".equals(role)) {
            StudentDao studentDao = ctx.getBean(StudentDao.class);
            Student student = studentDao.findByUsername(username);
            if (student != null && student.getPassword().equals(hash)) {
                startSession(req, student.getStudentId(), student.getUsername(), "STUDENT");
                resp.sendRedirect(req.getContextPath() + "/student/dashboard");
                return;
            }
        }
        showError(req, resp, "Invalid username or password.");
    }

    // Stores the login information in the HttpSession
    private void startSession(HttpServletRequest req, int userId, String username, String role) {
        HttpSession old = req.getSession(false);
        if (old != null) {
            old.invalidate();              // discard any old session before creating a new one
        }
        HttpSession session = req.getSession(true);
        session.setAttribute("userId", userId);
        session.setAttribute("username", username);
        session.setAttribute("role", role);
        session.setMaxInactiveInterval(30 * 60); // 30 minutes of inactivity
    }

    private void showError(HttpServletRequest req, HttpServletResponse resp, String message)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}
