package com.developer.hrmbackend.EmployeeRepository;

import com.developer.hrmbackend.Employee.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepo extends JpaRepository<Employee , Integer> {
}
