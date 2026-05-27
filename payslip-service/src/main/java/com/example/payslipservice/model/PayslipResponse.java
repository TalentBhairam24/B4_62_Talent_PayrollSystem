package com.example.payslipservice.model;

public class PayslipResponse {

    private int employeeId;
    private String employeeName;
    private int daysPresent;
    private double monthlySalary;

    public PayslipResponse() {
    }

    public PayslipResponse(int employeeId,
                           String employeeName,
                           int daysPresent,
                           double monthlySalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.daysPresent = daysPresent;
        this.monthlySalary = monthlySalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }
}