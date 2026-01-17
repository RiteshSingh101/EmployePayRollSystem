package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;
import com.payroll.model.Salary;
import com.payroll.model.User;
import com.payroll.service.PayrollService;
import com.payroll.util.PDFGenerator;

import javax.swing.*;
import java.awt.*;

public class UserSalaryFrame extends JFrame {

    private JTextArea txtSalary;
    private PayrollService payrollService = new PayrollService();

    public UserSalaryFrame(User user) {

        setTitle("My Salary");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        EmployeeDAO dao = new EmployeeDAO();
        Employee emp = dao.getEmployeeByUsername(user.getUsername());

        if (emp == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Employee record not found",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            dispose();
            return;
        }

        Salary salary = payrollService.calculateSalary(emp);

        txtSalary = new JTextArea();
        txtSalary.setEditable(false);
        txtSalary.setText(
                "Salary Slip\n\n" +
                        "Employee ID: " + emp.getEmpId() + "\n" +
                        "Name: " + emp.getName() + "\n" +
                        "Department: " + emp.getDepartment() + "\n\n" +
                        "Basic Salary: " + salary.getBasic() + "\n" +
                        "HRA (20%): " + salary.getHra() + "\n" +
                        "DA (10%): " + salary.getDa() + "\n" +
                        "PF (12%): " + salary.getPf() + "\n\n" +
                        "Net Salary: " + salary.getNetSalary()
        );

        JButton btnPDF = new JButton("Download Salary Slip (PDF)");

        add(new JScrollPane(txtSalary), BorderLayout.CENTER);
        add(btnPDF, BorderLayout.SOUTH);

        btnPDF.addActionListener(e -> {
            PDFGenerator.generateSalarySlip(emp, salary);
            JOptionPane.showMessageDialog(
                    this,
                    "Salary slip PDF generated successfully"
            );
        });
    }
}
