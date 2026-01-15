package com.developer.hrmbackend.model.io;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EmployeeRequest {

    private String  empId;
    private  String emailId;
    private String empName;
    private  String empAddress;
    private double  empSalary;



}
