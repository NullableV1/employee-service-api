package com.example.demo.controllers;

import com.example.demo.abstracts.EmployeeService;
import com.example.demo.abstracts.LeaveRequestService;
import com.example.demo.dtos.EmployeeCreate;
import com.example.demo.dtos.EmployeeUpdate;
import com.example.demo.dtos.LeaveRequestCreate;
import com.example.demo.models.Employee;
import com.example.demo.models.LeaveRequest;
import com.example.demo.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    // Field injection : @Autowired
    private final EmployeeService employeeService;

    @Autowired
    private LeaveRequestService leaveService;

    // Constructor injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Employee>>> findAll() {
        return new ResponseEntity<>(
                new GlobalResponse<>(employeeService.findAll())
                , HttpStatus.OK
        );
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> findOne(@PathVariable UUID employeeId) {
        Employee employee = employeeService.findOne(employeeId);
        return new ResponseEntity<>(new GlobalResponse<>(employee), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Employee>> createOne(
            @RequestBody @Valid EmployeeCreate emp) {
        return new ResponseEntity<>(new GlobalResponse<>(employeeService.createOne(emp)), HttpStatus.CREATED);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteOne(@PathVariable UUID employeeId) {
        employeeService.deleteOne(employeeId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> updateOne(
            @PathVariable UUID employeeId,
            @RequestBody @Valid EmployeeUpdate employee
    ) {
        Employee updatedEmployee = employeeService.updateOne(employeeId, employee);
        return new ResponseEntity<>(new GlobalResponse<>(updatedEmployee), HttpStatus.OK);
    }
    //leave request

    @PostMapping("/{employeeId}/leave-requests")
    public ResponseEntity<GlobalResponse<LeaveRequest>> createOneLeaveRequest(
            @PathVariable UUID employeeId,
            @RequestBody @Valid LeaveRequestCreate leaveRequestCreate
    ) {
        LeaveRequest leaveRequest = leaveService.createOne(leaveRequestCreate, employeeId);
        return new ResponseEntity<>(
                new GlobalResponse<>(
                        leaveRequest
                ),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{employeeId}/leave-requests")
    public ResponseEntity<GlobalResponse<List<LeaveRequest>>> findAllLeaveRequestsByEmployeeId(
            @PathVariable UUID employeeId
    ) {
        List<LeaveRequest> leaveRequests = leaveService.findAllByEmployeeId(employeeId);
        return new ResponseEntity<>(
                new GlobalResponse<>(leaveRequests)
                , HttpStatus.OK
        );
    }
}
