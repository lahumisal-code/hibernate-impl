package com.example.hibernate_impl.service;

import com.example.hibernate_impl.model.Employee;
import com.example.hibernate_impl.repository.EmployeeRepoCustomImpl;
import com.example.hibernate_impl.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


    EmployeeRepoCustomImpl employeeRepoCustom;

    public void save(Employee employee){
        employeeRepoCustom.saveEmployee(employee);
    }
}
