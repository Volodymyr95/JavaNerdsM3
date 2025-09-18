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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserUpdateServlet extends HttpServlet {
  private final static Logger logger = LoggerFactory.getLogger(UserUpdateServlet.class);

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
    logger.debug("Executing GET method");
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    updateUser(req, resp);
    req.setAttribute("users", userRepository.findAll());
    req.getRequestDispatcher("/WEB-INF/jsp/users.jsp").forward(req, resp);
    logger.debug("Executing POST method");
  }

  private void updateUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    User user = UserManager.bindUser(req);
    if (!userRepository.update(user)) {
      logger.error("Failed to update user with id {}", user.getId());
      resp.sendError(400);
      return;
    }
    logger.info("User with id {} updated", user.getId());
  }

  private User getUser(HttpServletRequest req) {
    Long id = Long.valueOf(req.getParameter("id"));
    logger.debug("Getting user with id {}", id);

    return userRepository.findById(id)
              .orElseThrow(() -> {
                logger.error("User with id {} not found", id);
                return new UserNotFoundException("User with id " + id + "not found");
              });
  }
}
