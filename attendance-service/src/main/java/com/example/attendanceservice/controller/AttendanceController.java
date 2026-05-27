package com.example.attendanceservice.controller;

import com.example.attendanceservice.model.Attendance;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @GetMapping("/{employeeId}")
    public Attendance getAttendance(
            @PathVariable int employeeId) {

        return new Attendance(employeeId, 24);
    }
}