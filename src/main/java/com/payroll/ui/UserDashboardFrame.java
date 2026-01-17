package com.payroll.ui;

import com.payroll.model.User;

import javax.swing.*;
import java.awt.*;

public class UserDashboardFrame extends JFrame {

    private User loggedInUser;

    public UserDashboardFrame(User user) {

        this.loggedInUser = user;

        setTitle("Employee Portal");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Welcome label
        JLabel lblWelcome = new JLabel(
                "Welcome, " + user.getUsername(),
                SwingConstants.CENTER
        );
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblWelcome, BorderLayout.NORTH);

        // Buttons panel
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton btnProfile = new JButton("My Profile");
        JButton btnSalary = new JButton("My Salary");
        JButton btnLogout = new JButton("Logout");

        panel.add(btnProfile);
        panel.add(btnSalary);
        panel.add(btnLogout);

        add(panel, BorderLayout.CENTER);

        // Logout
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        // (Next steps – we’ll implement these)
        btnProfile.addActionListener(e -> {
            new UserProfileFrame(user).setVisible(true);
        });


        btnSalary.addActionListener(e -> {
            new UserSalaryFrame(user).setVisible(true);
        });

    }
}
