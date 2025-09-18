package com.codegym.web.utils;

import com.codegym.web.model.User;
import com.codegym.web.servlets.UserDeleteServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserManager {
    private static final Logger logger = LoggerFactory.getLogger(UserManager.class);

    public static User bindUser(HttpServletRequest req) {
        String idStr = req.getParameter("id");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String email = req.getParameter("email");
        int age = Integer.parseInt(req.getParameter("age"));

        logger.debug("Binding user with id {}", idStr);

        if (idStr == null) {
            return new User(firstName, lastName, email, age);
        } else {
            Long id = Long.valueOf(idStr);
            return new User(id, firstName, lastName, email, age);
        }
    }
}
