package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeFrame extends JFrame {

    private JTextField txtName, txtDept, txtDesig, txtSalary, txtEmail;
    private DefaultTableModel model;
    private JTable table;
    private EmployeeDAO dao = new EmployeeDAO();

    public EmployeeFrame() {

        setTitle("Employee Management");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtName = new JTextField();
        txtDept = new JTextField();
        txtDesig = new JTextField();
        txtSalary = new JTextField();
        txtEmail = new JTextField();


        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        form.add(new JLabel("Name"));
        form.add(txtName);

        form.add(new JLabel("Department"));
        form.add(txtDept);

        form.add(new JLabel("Designation"));
        form.add(txtDesig);

        form.add(new JLabel("Basic Salary"));
        form.add(txtSalary);

        form.add(new JLabel("Email"));
        form.add(txtEmail);

        form.add(btnAdd);
        form.add(btnUpdate);

        form.add(btnDelete);
        form.add(new JLabel()); // empty cell




        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Department", "Designation", "Salary","Email"}, 0
        );

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtName.setText(String.valueOf(model.getValueAt(row, 1)));
                txtDept.setText(String.valueOf(model.getValueAt(row, 2)));
                txtDesig.setText(String.valueOf(model.getValueAt(row, 3)));
                txtSalary.setText(String.valueOf(model.getValueAt(row, 4)));

                Object emailObj = model.getValueAt(row, 5);
                txtEmail.setText(emailObj != null ? emailObj.toString() : "");
            }
        });


        // ADD
        btnAdd.addActionListener(e -> addEmployee());

        // UPDATE
        btnUpdate.addActionListener(e -> {

            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Select an employee first");
                return;
            }

            int empId = Integer.parseInt(model.getValueAt(row, 0).toString());

            Employee emp = new Employee(
                    txtName.getText().trim(),
                    txtDept.getText().trim(),
                    txtDesig.getText().trim(),
                    Double.parseDouble(txtSalary.getText().trim())
            );
            emp.setEmpId(empId);
            emp.setEmail(txtEmail.getText().trim());

            if (dao.updateEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "Employee Updated Successfully");
                loadEmployees();
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {

            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Select an employee first");
                return;
            }

            int empId = Integer.parseInt(model.getValueAt(row, 0).toString());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.deleteEmployee(empId)) {
                    JOptionPane.showMessageDialog(this, "Employee Deleted");
                    loadEmployees();
                }
            }
        });

        loadEmployees();
    }

    // ADD EMPLOYEE WITH DUPLICATE VALIDATION
    private void addEmployee() {

        Employee emp = new Employee(
                txtName.getText().trim(),
                txtDept.getText().trim(),
                txtDesig.getText().trim(),
                Double.parseDouble(txtSalary.getText().trim())
        );
        emp.setEmail(txtEmail.getText().trim());

        if (dao.addEmployee(emp)) {
            JOptionPane.showMessageDialog(this, "Employee Added Successfully");
            loadEmployees();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Employee already exists in this department",
                    "Duplicate Entry",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void loadEmployees() {

        model.setRowCount(0);
        List<Employee> list = dao.getAllEmployees();

        for (Employee e : list) {
            model.addRow(new Object[]{
                    e.getEmpId(),
                    e.getName(),
                    e.getDepartment(),
                    e.getDesignation(),
                    e.getBasicSalary(),
                    e.getEmail()
            });
        }
    }
}
