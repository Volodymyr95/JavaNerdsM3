package com.codegym.web.servlets;

import java.io.IOException;

import com.codegym.web.exceptions.UserNotFoundException;
import com.codegym.web.model.User;
import com.codegym.web.repository.InMemoryUserRepository;
import com.codegym.web.utils.UserManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserUpdateServlet extends HttpServlet {
  private final InMemoryUserRepository userRepository;

  public UserUpdateServlet(InMemoryUserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    User user = getUser(req);
    req.setAttribute("mode", "edit");
    req.setAttribute("user", user);
    req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    updateUser(req, resp);
    req.setAttribute("users", userRepository.findAll());
    req.getRequestDispatcher("/WEB-INF/jsp/users.jsp").forward(req, resp);
  }

  private void updateUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    User user = UserManager.bindUser(req);
    if (!userRepository.update(user)) {
      resp.sendError(400);
    }
  }

  private User getUser(HttpServletRequest req) {
    Long id = Long.valueOf(req.getParameter("id"));
    return userRepository.findById(id)
              .orElseThrow(() -> new UserNotFoundException("User with id " + id + "not found"));
  }
}
