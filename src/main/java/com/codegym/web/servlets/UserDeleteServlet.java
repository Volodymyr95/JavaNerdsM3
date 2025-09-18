package com.codegym.web.servlets;

import com.codegym.web.repository.InMemoryUserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class UserDeleteServlet extends HttpServlet {
    private final static Logger logger = LoggerFactory.getLogger(UserDeleteServlet.class);

    private final InMemoryUserRepository userRepository;

    public UserDeleteServlet(InMemoryUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        deleteUser(req);
        req.setAttribute("users", userRepository.findAll());
        req.getRequestDispatcher("/WEB-INF/jsp/users.jsp").forward(req, resp);
        logger.debug("Executing POST method");
    }

    private void deleteUser(HttpServletRequest req) {
        Long id = Long.valueOf(req.getParameter("id"));
        userRepository.delete(id);
        logger.info("User with id {} deleted", id);
    }
}
