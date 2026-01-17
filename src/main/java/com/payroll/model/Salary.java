package com.payroll.model;

public class Salary {

    private int empId;
    private double basic;
    private double hra;
    private double da;
    private double pf;
    private double netSalary;

    public Salary(int empId, double basic) {
        this.empId = empId;
        this.basic = basic;
        calculate();
    }

    private void calculate() {
        hra = basic * 0.20;
        da = basic * 0.10;
        pf = basic * 0.12;
        netSalary = basic + hra + da - pf;
    }

    public int getEmpId() {
        return empId;
    }

    public double getBasic() {
        return basic;
    }

    public double getHra() {
        return hra;
    }

    public double getDa() {
        return da;
    }

    public double getPf() {
        return pf;
    }

    public double getNetSalary() {
        return netSalary;
    }
}
