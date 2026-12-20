package com.example.hibernate_impl.repository;

import com.example.hibernate_impl.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepoCustomImpl implements EmployeeRepoCustom {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public void saveEmployee(Employee employee) {
        manager.persist(employee);
    }

}
