package com.empmgmt.employee.controller;

import com.empmgmt.employee.dto.EmployeeDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    @GetMapping("/get")
    public EmployeeDTO getEmployee(){
        log.debug("Inside getEmployee");
        return new EmployeeDTO(123,"Mangesh","IT",1231230.0);
    }

    @PostMapping("/save")
    public boolean saveEmployee(@RequestBody EmployeeDTO employeeDTO){
        log.info("Inside saveEmployee");
        return employeeDTO != null;
    }

    @PutMapping("/update")
    public boolean update(@RequestBody EmployeeDTO employeeDTO){
        log.info("Inside update Employee");
        return  employeeDTO != null;
    }

    @PatchMapping("/setSalary/{salary}")
    public long setSalary(@PathVariable("salary")Long salary){
        log.info("Salary updated to "+ salary);
        return  salary;
    }

    @PatchMapping("/setDept")
    public String setDept(@RequestParam(required = false) String dept) {
        log.info("Department updated to"+ dept);
        return dept;
    }
}
