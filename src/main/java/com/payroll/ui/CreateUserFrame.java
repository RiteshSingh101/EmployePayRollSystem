package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.UserDAO;
import com.payroll.model.Employee;
import com.payroll.util.EmailService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CreateUserFrame extends JFrame {

    private JComboBox<Employee> cmbEmployee;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private EmployeeDAO employeeDAO = new EmployeeDAO();
    private UserDAO userDAO = new UserDAO();

    public CreateUserFrame() {

        setTitle("Create User Account");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        List<Employee> employees = employeeDAO.getAllEmployees();
        cmbEmployee = new JComboBox<>(employees.toArray(new Employee[0]));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnCreate = new JButton("Create User");

        panel.add(new JLabel("Select Employee"));
        panel.add(cmbEmployee);

        panel.add(new JLabel("Username"));
        panel.add(txtUsername);

        panel.add(new JLabel("Password"));
        panel.add(txtPassword);

        panel.add(new JLabel());
        panel.add(btnCreate);

        add(panel, BorderLayout.CENTER);

        btnCreate.addActionListener(e -> createUser());
    }

    private void createUser() {

        Employee emp = (Employee) cmbEmployee.getSelectedItem();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        // 1️⃣ Basic validation
        if (emp == null || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 2️⃣ Username duplicate check (THIS IS WHAT YOU ASKED)
        if (userDAO.usernameExists(username)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists. Please choose another.",
                    "Duplicate Username",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 3️⃣ Create user
        boolean success = userDAO.createUser(username, password, "USER");

        if (success) {

            // 4️⃣ Send email safely
            try {
                EmailService.sendCredentials(
                        emp.getEmail(),
                        username,
                        password
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "User created, but email failed to send",
                        "Email Warning",
                        JOptionPane.WARNING_MESSAGE
                );
            }

            JOptionPane.showMessageDialog(
                    this,
                    "User created successfully"
            );
            dispose();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to create user",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
