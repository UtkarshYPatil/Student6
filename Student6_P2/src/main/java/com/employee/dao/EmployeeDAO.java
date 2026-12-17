package com.employee.dao;

import com.employee.db.DBConnection;
import com.employee.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void add(Employee e) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO employee_directory (emp_id, name, department, email, salary) VALUES (?, ?, ?, ?, ?)")) {
            ps.setInt(1, e.getEmpId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.setString(4, e.getEmail());
            ps.setDouble(5, e.getSalary());
            ps.executeUpdate();
        }
    }

    public List<Employee> findAll() throws SQLException {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM employee_directory ORDER BY emp_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(toEmployee(rs));
        }
        return list;
    }

    public Employee findById(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM employee_directory WHERE emp_id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toEmployee(rs) : null;
            }
        }
    }

    public int update(Employee e) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE employee_directory SET name = ?, department = ?, email = ?, salary = ? WHERE emp_id = ?")) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setString(3, e.getEmail());
            ps.setDouble(4, e.getSalary());
            ps.setInt(5, e.getEmpId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM employee_directory WHERE emp_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private Employee toEmployee(ResultSet rs) throws SQLException {
        return new Employee(rs.getInt("emp_id"), rs.getString("name"), rs.getString("department"),
                rs.getString("email"), rs.getDouble("salary"));
    }
}
