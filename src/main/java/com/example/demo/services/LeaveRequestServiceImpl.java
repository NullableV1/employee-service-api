package com.example.demo.services;

import com.example.demo.abstracts.LeaveRequestService;
import com.example.demo.dtos.LeaveRequestCreate;
import com.example.demo.models.Employee;
import com.example.demo.models.LeaveRequest;
import com.example.demo.repos.EmployeeRepo;
import com.example.demo.repos.LeaveRequestRepo;
import com.example.demo.shared.CustomResponseException;
import com.example.demo.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private LeaveRequestRepo leaveRequestRepo;
    @Autowired
    private SecurityUtils securityUtils;

    @Override
    @PreAuthorize("hasRole('ADMIN') OR @securityUtils.isOwner(#employeeId)")
    public LeaveRequest createOne(
            LeaveRequestCreate leaveRequestCreate,
            UUID employeeId
    ) {
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + employeeId + " Not Found"
                ));
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setStatus("PENDING");
        leaveRequest.setReason(leaveRequestCreate.reason());
        leaveRequest.setStartDate(leaveRequestCreate.startDate());
        leaveRequest.setEndDate(leaveRequestCreate.endDate());
        leaveRequest.setEmployee(employee);
        leaveRequestRepo.save(leaveRequest);
        return leaveRequest;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') OR @securityUtils.isOwner(#employeeId)")
    public List<LeaveRequest> findAllByEmployeeId(UUID employeeId) {
        return leaveRequestRepo.findAllByEmployeeId(employeeId);
    }
}
