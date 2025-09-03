package com.example.myIde.spring.spring1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class JavaConfig {
    @Bean
    public Employee stud(){
        return new Employee(1,"John");
    }
    @Bean
    public Department d(){
        return new Department(101,"IT",stud());
    }
}
