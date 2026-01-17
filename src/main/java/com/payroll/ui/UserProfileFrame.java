package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;
import com.payroll.model.User;

import javax.swing.*;
import java.awt.*;

public class UserProfileFrame extends JFrame {

    public UserProfileFrame(User user) {

        setTitle("My Profile");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        EmployeeDAO dao = new EmployeeDAO();
        Employee emp = dao.getEmployeeByUsername(user.getUsername());

        if (emp == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Employee profile not found",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            dispose();
            return;
        }

        add(new JLabel("Employee ID:"));
        add(new JLabel(String.valueOf(emp.getEmpId())));

        add(new JLabel("Name:"));
        add(new JLabel(emp.getName()));

        add(new JLabel("Department:"));
        add(new JLabel(emp.getDepartment()));

        add(new JLabel("Designation:"));
        add(new JLabel(emp.getDesignation()));

        add(new JLabel("Basic Salary:"));
        add(new JLabel(String.valueOf(emp.getBasicSalary())));
    }
}
