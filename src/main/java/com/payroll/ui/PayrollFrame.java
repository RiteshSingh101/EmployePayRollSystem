package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;
import com.payroll.model.Salary;
import com.payroll.service.PayrollService;
import com.payroll.util.PDFGenerator;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PayrollFrame extends JFrame {

    private JComboBox<Employee> cmbEmployee;
    private JTextArea txtResult;

    private PayrollService payrollService = new PayrollService();

    public PayrollFrame() {

        setTitle("Payroll Calculation");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // Fetch employees
        EmployeeDAO dao = new EmployeeDAO();
        List<Employee> employees = dao.getAllEmployees();

        cmbEmployee = new JComboBox<>(employees.toArray(new Employee[0]));

        JButton btnCalculate = new JButton("Calculate Salary");
        JButton btnPDF = new JButton("Generate PDF");

        // Top Panel
        JPanel top = new JPanel(new GridLayout(4, 1, 5, 5));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        top.add(new JLabel("Select Employee:"));
        top.add(cmbEmployee);
        top.add(btnCalculate);
        top.add(btnPDF);

        add(top, BorderLayout.NORTH);

        // Result Area
        txtResult = new JTextArea();
        txtResult.setEditable(false);
        add(new JScrollPane(txtResult), BorderLayout.CENTER);

        // Calculate Salary Action
        btnCalculate.addActionListener(e -> calculateSalary());

        // Generate PDF Action
        btnPDF.addActionListener(e -> {

            Employee emp = (Employee) cmbEmployee.getSelectedItem();
            if (emp == null) {
                JOptionPane.showMessageDialog(this, "Select an employee first");
                return;
            }

            Salary salary = payrollService.calculateSalary(emp);

            PDFGenerator.generateSalarySlip(emp, salary);

            JOptionPane.showMessageDialog(
                    this,
                    "Salary slip PDF generated successfully"
            );
        });
    }

    private void calculateSalary() {

        Employee emp = (Employee) cmbEmployee.getSelectedItem();
        if (emp == null) return;

        Salary salary = payrollService.calculateSalary(emp);

        txtResult.setText(
                "Salary Slip\n\n" +
                        "Employee ID: " + emp.getEmpId() + "\n" +
                        "Name: " + emp.getName() + "\n" +
                        "Department: " + emp.getDepartment() + "\n" +
                        "Designation: " + emp.getDesignation() + "\n\n" +
                        "Basic Salary: " + salary.getBasic() + "\n" +
                        "HRA (20%): " + salary.getHra() + "\n" +
                        "DA (10%): " + salary.getDa() + "\n" +
                        "PF (12%): " + salary.getPf() + "\n\n" +
                        "Net Salary: " + salary.getNetSalary()
        );
    }
}
