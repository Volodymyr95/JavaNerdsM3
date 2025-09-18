package com.codegym.web.utils;

import com.codegym.web.model.User;
import jakarta.servlet.http.HttpServletRequest;

public class UserManager {

    public static User bindUser(HttpServletRequest req) {
        String idStr = req.getParameter("id");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String email = req.getParameter("email");
        int age = Integer.parseInt(req.getParameter("age"));

        if (idStr == null) {
            return new User(firstName, lastName, email, age);
        } else {
            Long id = Long.valueOf(idStr);
            return new User(id, firstName, lastName, email, age);
        }
    }
}
