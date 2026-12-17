package com.login;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Login</title><link rel='stylesheet' href='style.css'></head><body><div class='page'>");

        if (UserValidator.isValid(username, password)) {
            out.println("<h1>Welcome, " + username + "!</h1>");
            out.println("<p class='success'>You have logged in successfully.</p>");
        } else {
            // the password is never printed
            out.println("<p class='error'>Invalid username or password.</p>");
            out.println("<a class='button' href='index.html'>Try again</a>");
        }
        out.println("</div></body></html>");
    }
}
