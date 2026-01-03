package com.controller;
import com.dto.EmployeeDTO;
import com.service.EmployeeService;

public class MyController {

    private EmployeeService employeeService;

    public MyController() {
        employeeService = new EmployeeService();
    }

    public int addEmployee(EmployeeDTO edto) {
        int res = employeeService.addEmployee(edto);
        return res;
    }
}
