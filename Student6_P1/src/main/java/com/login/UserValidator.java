package com.login;

// all credential checks are here, so this class can later be replaced by a database lookup
public class UserValidator {

    public static boolean isValid(String username, String password) {
        if (username == null || password == null) return false;
        return ("admin".equals(username) && "admin123".equals(password))
                || ("student".equals(username) && "student123".equals(password))
                || ("faculty".equals(username) && "faculty123".equals(password));
    }
}
