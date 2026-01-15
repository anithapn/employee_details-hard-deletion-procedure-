package com.developer.hrmbackend.service;

import com.developer.hrmbackend.model.Employee;
import com.developer.hrmbackend.model.io.EmployeeRequest;
import com.developer.hrmbackend.model.io.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse add(EmployeeRequest request);
     List<EmployeeResponse> read();
    void delete(String empId);
    Employee updateEmploy(Employee employee,String empId);


    }
