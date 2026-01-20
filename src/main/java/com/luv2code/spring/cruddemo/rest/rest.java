package com.luv2code.spring.cruddemo.rest;
import com.luv2code.spring.cruddemo.entity.employee;
import com.luv2code.spring.cruddemo.service.employeeService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class rest {
    private employeeService employeeService;
    private JsonMapper jsonMapper;
    public rest (employeeService employeeService, JsonMapper jsonMapper)
    {
        this.jsonMapper=jsonMapper;
        this.employeeService = employeeService;

    }
    @GetMapping("/employees")
    public List<employee> findAll(){
        return employeeService.findAll();
    }
    @GetMapping("/employees/{employeeID}")
    public employee getEmployee(@PathVariable("employeeID") int employeeID){
        employee employee = employeeService.findById(employeeID);
        if(employee == null){
            throw new RuntimeException("employee not found");
        }
        return employeeService.findById(employeeID);
    }
    @PostMapping("/employees")
    public employee addEmployee(@RequestBody employee employee) {
        employee.setId(0);
        employee savedEmployee = employeeService.save(employee);
        return savedEmployee;
    }
    @PutMapping("/employees")
    public employee updateEmployee(@RequestBody employee employee) {
        employee updateEmployee = employeeService.save(employee);
        return updateEmployee;
    }
    @Transactional
    @PatchMapping("/employees/{employeeId}")
    public employee patchEmployee(@PathVariable int employeeId,@RequestBody Map<String,Object> patchPayLoad){
        employee employee = employeeService.findById(employeeId);
        if(employee == null){
            throw new RuntimeException("employee not found");
        }
        if(patchPayLoad.containsKey("id")){
            throw new RuntimeException("id is not allowed in request body");
        }
        employee patchedemployee = jsonMapper.updateValue(employee,patchPayLoad);
        employee updateEmployee =  employeeService.save(patchedemployee);
        return updateEmployee;
    }
    @DeleteMapping("/employees/{employeeID}")
    public String deleteEmployee(@PathVariable int employeeID){
        employee  employee = employeeService.findById(employeeID);
        if(employee == null){
            throw new RuntimeException("employee not found");
        }
        employeeService.deleteById(employeeID);
        return "employee deleted";
    }
}
