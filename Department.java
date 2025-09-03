package com.example.myIde.spring.spring1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Department {
   

    @Autowired
    private Employee emp;
    private int departmentId;
    private String departmentName;
    // Constructor injection
    public Department(int departmentId, String departmentName, Employee employee) {
        this.departmentId=departmentId;
        this.departmentName=departmentName;
        this.emp = employee;
    }
public int getDepartmentId() {
    return departmentId;
}

public void setDepartmentId(int departmentId) {
    this.departmentId = departmentId;
}

public String getDepartmentName() {
    return departmentName;
}

public void setDepartmentName(String departmentName) {
    this.departmentName = departmentName;
}


    // Getter for employee
    public Employee getEmployee() {
        return emp;
    }

    // Setter for employee
    public void setEmployee(Employee employee) {
        this.emp = employee;
    }

   
}
