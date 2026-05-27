package com.example.payslipservice.service;

import com.example.payslipservice.model.Attendance;
import com.example.payslipservice.model.Employee;
import com.example.payslipservice.model.PayslipResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PayslipService {

    @Autowired
    private RestTemplate restTemplate;

    public PayslipResponse generatePayslip(int employeeId) {

        Employee employee =
                restTemplate.getForObject(
                        "http://localhost:9201/employee/" + employeeId,
                        Employee.class
                );

        Attendance attendance =
                restTemplate.getForObject(
                        "http://localhost:9202/attendance/" + employeeId,
                        Attendance.class
                );

        double salary =
                employee.getSalaryPerDay()
                        * attendance.getDaysPresent();

        return new PayslipResponse(
                employee.getId(),
                employee.getName(),
                attendance.getDaysPresent(),
                salary
        );
    }
}