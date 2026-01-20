package com.luv2code.spring.cruddemo.service;

import com.luv2code.spring.cruddemo.dao.employeeDao;
import com.luv2code.spring.cruddemo.entity.employee;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class employeeServiceImp implements employeeService{
    private employeeDao employeeDao;
    public employeeServiceImp(employeeDao employeeDao){
        this.employeeDao=employeeDao;
    }
    @Override
    public List<employee> findAll() {
        return employeeDao.findAll();
    }
    @Transactional
    @Override
    public employee save(employee employee) {
        return employeeDao.save(employee);
    }

    @Override
    public employee findById(int id) {
        return employeeDao.findById(id);
    }
    @Transactional
    @Override
    public void deleteById(int id) {
        employeeDao.deleteById(id);
    }
}
