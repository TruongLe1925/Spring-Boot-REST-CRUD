package com.luv2code.spring.cruddemo.service;

import com.luv2code.spring.cruddemo.entity.employee;

import java.util.List;

public interface employeeService {
    public List<employee> findAll();
    employee save(employee employee);
    employee findById(int id);
    void deleteById(int id);
}
