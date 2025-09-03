package com.example.myIde.spring.spring1;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class EmployeeDriver {
    public static void main(String[] args) {

//        ApplicationContext context = new ClassPathXmlApplicationContext("springConfig.xml");
//        TrainingService trainingService = context.getBean("trainService", TrainingService.class);
//        trainingService.getProjectDetails();
//        ApplicationContext context=new AnnotationConfigApplicationContext(JavaConfig.class);
//        Student student=context.getBean("getStudent", Student.class);
//        System.out.println(student.getAge());
//        ApplicationContext context=new AnnotationConfigApplicationContext(JavaAnnotationConfig.class);
        ApplicationContext c=new AnnotationConfigApplicationContext(JavaConfig.class);
    Department d=c.getBean(Department.class);
    System.out.println("Department Details");
    System.out.println(d.getEmployee().getName());
    System.out.println(d.getEmployee().getId());
    System.out.println(d.getDepartmentId());
    System.out.println(d.getDepartmentName());
    }


}
