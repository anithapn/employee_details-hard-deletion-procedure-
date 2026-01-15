package com.developer.hrmbackend.controller;
import com.developer.hrmbackend.model.Employee;
import com.developer.hrmbackend.model.io.EmployeeRequest;
import com.developer.hrmbackend.model.io.EmployeeResponse;
import com.developer.hrmbackend.service.EmployeeServiceImpl;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/employ")
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeController {
    @Autowired
    private EmployeeServiceImpl employeeServiceImpl;
    @GetMapping
    public List<EmployeeResponse>readEmployee()
    {
        return employeeServiceImpl.read();
    }
    @PostMapping
    public EmployeeResponse addEmployee(@RequestBody EmployeeRequest request)
    {
        return  employeeServiceImpl.add(request);
    }
    @PutMapping("/{empId}")
    public Employee update(@RequestBody Employee employee,@PathVariable String empId)
    {
        return  employeeServiceImpl.updateEmploy(employee,empId);
    }
    @DeleteMapping("/{empId}")
    public void deleteEmploy(@PathVariable String empId)
    {
         employeeServiceImpl.delete(empId);

    }
}
