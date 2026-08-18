package com.example.demo.abstracts;

import com.example.demo.dtos.LeaveRequestCreate;
import com.example.demo.models.LeaveRequest;

import java.util.List;
import java.util.UUID;

public interface LeaveRequestService {
    LeaveRequest createOne(LeaveRequestCreate leaveRequestCreate, UUID employeeId);

    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);
}
