package com.example.myIde.spring.spring1;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {
    ApplicationContext c=new AnnotationConfigApplicationContext();
    Department d=c.getBean(Department.class);
    System.out.println("Department Details");
    System.out.println(d.getEmployee().getName());
    System.out.println(d.getEmployee().getId());
    System.out.println(d.getDepartmentId());
    System.out.println(d.getDepartmentName());
    
    }
}

