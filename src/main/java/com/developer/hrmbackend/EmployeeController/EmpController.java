package com.developer.hrmbackend.EmployeeController;

import com.developer.hrmbackend.Employee.Employee;

import com.developer.hrmbackend.EmployeeService.EmpService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employ")
@AllArgsConstructor
@NoArgsConstructor
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public List<Employee> getEmploy()
    {
        return empService.getEmploy();
    }


    @PostMapping
    public Employee saveEmploy(@RequestBody Employee employee)
    {
        return  empService.saveEmploy(employee);
    }

    @GetMapping("/{empId}")
    public Optional<Employee> getEmpById(@PathVariable int empId)
    {
        return  empService.getEmpById(empId);
    }

    @PutMapping("/{empId}")
    public Employee updateEmploy(@PathVariable int empId,@RequestBody Employee employee)
    {
        return  empService.updateEmploy(empId,employee);
    }
    @DeleteMapping("/{empId}")
    public void deleteEmploy(@PathVariable int empId)
    {
         empService.deleteEmploy(empId);
    }
}
