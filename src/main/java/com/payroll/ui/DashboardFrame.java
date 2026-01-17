package com.payroll.ui;

import com.payroll.model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private User loggedInUser;

    public DashboardFrame(User user) {

        this.loggedInUser = user;

        setTitle("Employee Payroll System - Dashboard");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top label
        JLabel lblWelcome = new JLabel(
                "Welcome, " + user.getUsername() + " (" + user.getRole() + ")",
                SwingConstants.CENTER
        );
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblWelcome, BorderLayout.NORTH);

        // Center panel (4 buttons)
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton btnCreateUser = new JButton("Create User Account");
        JButton btnEmployee = new JButton("Employee Management");
        JButton btnPayroll = new JButton("Payroll");
        JButton btnLogout = new JButton("Logout");

        panel.add(btnCreateUser);
        panel.add(btnEmployee);
        panel.add(btnPayroll);
        panel.add(btnLogout);

        add(panel, BorderLayout.CENTER);

        // ================= ACTION LISTENERS =================

        // Create User Account
        btnCreateUser.addActionListener(e -> {
            new CreateUserFrame().setVisible(true);
        });

        // Employee Management
        btnEmployee.addActionListener(e -> {
            new EmployeeFrame().setVisible(true);
        });

        // Payroll
        btnPayroll.addActionListener(e -> {
            new PayrollFrame().setVisible(true);
        });

        // Logout
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }
}
