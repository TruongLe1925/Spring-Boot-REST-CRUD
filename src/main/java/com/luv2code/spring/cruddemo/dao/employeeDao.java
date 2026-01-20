package com.luv2code.spring.cruddemo.dao;

import com.luv2code.spring.cruddemo.entity.employee;

import java.util.List;

public interface employeeDao {
    List<employee> findAll();
    employee save(employee employee);
    employee findById(int id);
    void deleteById(int id);
}
