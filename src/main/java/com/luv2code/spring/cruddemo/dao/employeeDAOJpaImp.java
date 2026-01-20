package com.luv2code.spring.cruddemo.dao;

import com.luv2code.spring.cruddemo.entity.employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class employeeDAOJpaImp implements employeeDao{
    private EntityManager entityManager;
    @Autowired
    public employeeDAOJpaImp(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    @Override
    public List<employee> findAll() {
        TypedQuery<employee> employees = entityManager.createQuery("FROM employee", employee.class);
        return employees.getResultList();
    }

    @Override
    public employee save(employee employee) {
        employee savedEmployee = entityManager.merge(employee);
        return savedEmployee;
    }

    @Override
    public employee findById(int id) {
        employee employee = entityManager.find(employee.class, id);
        return employee;
    }

    @Override
    public void deleteById(int id) {
        employee employee = entityManager.find(employee.class, id);
        entityManager.remove(employee);
    }

}
