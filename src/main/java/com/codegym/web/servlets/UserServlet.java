package com.codegym.web.servlets;

import java.io.IOException;
import com.codegym.web.repository.InMemoryUserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserServlet extends HttpServlet {
  private static final Logger logger = LoggerFactory.getLogger(UserServlet.class);

  private final InMemoryUserRepository userRepository;

  public UserServlet(InMemoryUserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("users", userRepository.findAll());
    req.getRequestDispatcher("/WEB-INF/jsp/users.jsp").forward(req, resp);
    logger.debug("Executing GET method");
  }
}
