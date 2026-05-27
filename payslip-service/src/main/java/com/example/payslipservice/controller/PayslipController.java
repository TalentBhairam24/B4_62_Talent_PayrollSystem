package com.example.payslipservice.controller;

import com.example.payslipservice.model.PayslipResponse;
import com.example.payslipservice.service.PayslipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payslip")
public class PayslipController {

    @Autowired
    private PayslipService payslipService;

    @GetMapping("/{employeeId}")
    public PayslipResponse getPayslip(
            @PathVariable int employeeId) {

        return payslipService.generatePayslip(employeeId);
    }
}