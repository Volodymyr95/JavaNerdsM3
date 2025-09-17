package com.codegym.web.servlets;
import com.codegym.utils.UserUtils;
import com.codegym.web.model.User;
import com.codegym.web.repository.InMemoryUserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/users/create")
public class CreateUserServlet extends BaseUserServlet {
    public CreateUserServlet(InMemoryUserRepository userRepository) {
        super(userRepository);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            User user = UserUtils.bindUser(req);
            userRepository.save(user);
            LOGGER.info("User created: " + user);
            forwardToUsers(req, resp, "User created successfully");
        } catch (ServletException e) {
            sendError(req, resp, 400, e.getMessage());
        }
    }
}

