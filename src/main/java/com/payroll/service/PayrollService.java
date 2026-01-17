package com.payroll.service;

import com.payroll.model.Employee;
import com.payroll.model.Salary;

public class PayrollService {

    public Salary calculateSalary(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        return new Salary(
                employee.getEmpId(),
                employee.getBasicSalary()
        );
    }
}
