package com.developer.hrmbackend.service;
import com.developer.hrmbackend.model.Employee;
import com.developer.hrmbackend.model.io.EmployeeRequest;
import com.developer.hrmbackend.model.io.EmployeeResponse;
import com.developer.hrmbackend.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
@Builder
@Service
@AllArgsConstructor

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository  employeeRepository ;
    @Override
    public EmployeeResponse add(EmployeeRequest request) {
        Employee  newEmployee=convertToEntity (request);
        newEmployee=employeeRepository.save(newEmployee);
        return  convertToResponse(newEmployee);
    }
    private Employee convertToEntity(EmployeeRequest request) {
        return Employee.builder()
                .empId(UUID.randomUUID().toString())
                .emailId(request.getEmailId())
                .empName(request.getEmpName())
                .empAddress(request.getEmpAddress())
                .empSalary(request.getEmpSalary())
                .build();
    }
    private EmployeeResponse convertToResponse(Employee newEmployee){
        return EmployeeResponse.builder()
       .empId(UUID.randomUUID().toString())
       .emailId(newEmployee.getEmailId())
       .empName(newEmployee.getEmpName())
       .empAddress(newEmployee.getEmpAddress())
                .empSalary(newEmployee.getEmpSalary())
                .createdAt(newEmployee.getCreatedAt())
        .updatedAt(newEmployee.getUpdatedAt())
                .build();
    }
    public List<EmployeeResponse> read() {
        return  employeeRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

    }
    public void delete(String empId) {
            Employee existingEmployee =employeeRepository.findByEmpId(empId);
            employeeRepository.delete(existingEmployee);

        }
        @Override
    public Employee updateEmploy(Employee employee, String empId) {
        Employee employee1= employeeRepository.findByEmpId(empId);
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpSalary(employee.getEmpSalary());
        return  employeeRepository.save(employee1);
    }
}
