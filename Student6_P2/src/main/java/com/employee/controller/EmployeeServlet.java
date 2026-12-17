package com.employee.controller;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    private final EmployeeDAO dao = new EmployeeDAO();

    // GET: list all, search (?searchId=) or open the edit form (?editId=)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String editId = request.getParameter("editId");
            if (editId != null) {
                Employee e = dao.findById(Integer.parseInt(editId));
                if (e != null) {
                    request.setAttribute("employee", e);
                    request.getRequestDispatcher("/WEB-INF/views/edit.jsp").forward(request, response);
                    return;
                }
                request.setAttribute("error", "Employee " + editId + " not found.");
            }

            String searchId = request.getParameter("searchId");
            if (searchId != null && !searchId.isBlank()) {
                Employee e = dao.findById(Integer.parseInt(searchId.trim()));
                if (e == null) request.setAttribute("error", "No employee with ID " + searchId);
                request.setAttribute("employees", e == null ? List.of() : List.of(e));
            } else {
                request.setAttribute("employees", dao.findAll());
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Employee ID must be a number.");
            request.setAttribute("employees", List.of());
        } catch (SQLException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.setAttribute("employees", List.of());
        }
        request.getRequestDispatcher("/WEB-INF/views/employees.jsp").forward(request, response);
    }

    // POST: action = add, update or delete
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String message;
        try {
            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("empId"));
                message = dao.delete(id) > 0 ? "Employee " + id + " deleted." : "Employee " + id + " not found.";
            } else {
                Employee e = readEmployee(request);
                if ("add".equals(action)) {
                    if (dao.findById(e.getEmpId()) != null) {
                        message = "Employee ID " + e.getEmpId() + " already exists.";
                    } else {
                        dao.add(e);
                        message = "Employee " + e.getEmpId() + " added.";
                    }
                } else {
                    message = dao.update(e) > 0 ? "Employee " + e.getEmpId() + " updated." : "Employee " + e.getEmpId() + " not found.";
                }
            }
        } catch (IllegalArgumentException e) {
            message = "Invalid data: " + e.getMessage();
        } catch (SQLException e) {
            message = "Database error: " + e.getMessage();
        }
        request.setAttribute("message", message);
        doGet(request, response);
    }

    // reads and validates the form fields
    private Employee readEmployee(HttpServletRequest request) {
        String id = request.getParameter("empId");
        String name = request.getParameter("name");
        String dept = request.getParameter("department");
        String email = request.getParameter("email");
        String salary = request.getParameter("salary");

        if (isEmpty(id) || isEmpty(name) || isEmpty(dept) || isEmpty(email) || isEmpty(salary)) {
            throw new IllegalArgumentException("all fields are required");
        }
        if (!email.trim().matches("[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}")) {
            throw new IllegalArgumentException("email is not valid");
        }
        double sal;
        try {
            sal = Double.parseDouble(salary.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("salary must be a number");
        }
        if (sal <= 0) throw new IllegalArgumentException("salary must be greater than 0");

        int empId;
        try {
            empId = Integer.parseInt(id.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("employee ID must be a number");
        }
        return new Employee(empId, name.trim(), dept.trim(), email.trim(), sal);
    }

    private boolean isEmpty(String s) {
        return s == null || s.isBlank();
    }
}
