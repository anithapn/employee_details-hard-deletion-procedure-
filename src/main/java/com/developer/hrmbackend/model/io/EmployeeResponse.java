package com.developer.hrmbackend.model.io;
import lombok.Builder;
import lombok.Data;
import java.sql.Timestamp;
@Data
@Builder
public class EmployeeResponse {
    private  String empId;
    private  String emailId;
    private String empName;
    private  String empAddress;
    private double  empSalary;
    private Timestamp createdAt;
    private  Timestamp updatedAt;
    private boolean active=false;
}
