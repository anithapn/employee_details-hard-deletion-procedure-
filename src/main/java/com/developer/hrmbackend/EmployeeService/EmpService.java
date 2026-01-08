package com.developer.hrmbackend.EmployeeService;

import com.developer.hrmbackend.Employee.Employee;
import com.developer.hrmbackend.EmployeeRepository.EmpRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpService
{
    @Autowired
    private final EmpRepo empRepo;

    public List<Employee> getEmploy()
    {
        return  empRepo.findAll();
    }

    public Employee saveEmploy(Employee employee)
    {
        return empRepo.save(employee);
    }

    public Optional<Employee> getEmpById(int empId)
    {
        return Optional.of(empRepo.findById(empId).orElseThrow(() -> new RuntimeException("employee id does not exist")));
    }

    public Employee updateEmploy(int empId,Employee employee)
    {
        Employee employee1= empRepo.findById(empId).orElseThrow();
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpSalary(employee.getEmpSalary());
        return  empRepo.save(employee1);
    }
    public void deleteEmploy(int empId)
    {
        empRepo.deleteById(empId);
    }
}
