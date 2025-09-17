package com.codegym.web.servlets;

import com.codegym.web.repository.InMemoryUserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Logger;

public abstract class BaseUserServlet extends HttpServlet {
    protected static final Logger LOGGER = Logger.getLogger(BaseUserServlet.class.getName());
    protected static final String USERS_JSP = "/WEB-INF/jsp/users.jsp";
    protected static final String FORM_JSP = "/WEB-INF/jsp/form.jsp";
    protected final InMemoryUserRepository userRepository;

    public BaseUserServlet(InMemoryUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    protected void forwardToUsers(HttpServletRequest req, HttpServletResponse resp, String message) throws ServletException, IOException {
        req.setAttribute("users", userRepository.findAll());
        if (message != null) {
            req.setAttribute("message", message);
        }
        req.getRequestDispatcher(USERS_JSP).forward(req, resp);
    }

    protected void sendError(HttpServletRequest req, HttpServletResponse resp, int status, String message) throws IOException, ServletException {
        req.setAttribute("users", userRepository.findAll());
        req.setAttribute("error", message);
        resp.sendError(status, message);
        req.getRequestDispatcher(USERS_JSP).forward(req, resp);
    }
}
