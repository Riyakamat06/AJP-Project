package com.sms.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Runs before every /admin/* and /student/* URL.
 *  - no session / not logged in      -> redirect to login
 *  - student trying to open /admin/* -> 403 Forbidden (and admin on /student/*)
 * This is how unauthorized access is restricted using session management.
 */
@WebFilter(urlPatterns = {"/admin/*", "/student/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // Stop the browser from caching protected pages (so Back button after logout shows nothing)
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        HttpSession session = req.getSession(false);
        String role = (session == null) ? null : (String) session.getAttribute("role");
        String path = req.getRequestURI().substring(req.getContextPath().length());

        if (role == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        if (path.startsWith("/admin") && !"ADMIN".equals(role)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied: administrators only.");
            return;
        }
        if (path.startsWith("/student") && !"STUDENT".equals(role)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied: students only.");
            return;
        }
        chain.doFilter(request, response); // allowed
    }
}
