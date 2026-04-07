package com.employee.demo.controller;


import com.employee.demo.dto.EmployeeDto;
import com.employee.demo.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployeeDto=employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable("id") Long employeeId){
        EmployeeDto getEmployeeDto = employeeService.getEmployeeById(employeeId);
        return ResponseEntity.ok(getEmployeeDto);
    }
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
        List<EmployeeDto> getAllEmployeeDto=employeeService.getAllEmployee();
        return ResponseEntity.ok(getAllEmployeeDto);
    }

    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updatedEmployee(@PathVariable("id") Long employeeId,
                                                       @RequestBody EmployeeDto updatedEmployee){
       EmployeeDto updatedEmployeeDto=employeeService.updateEmployee(employeeId,updatedEmployee);
       return ResponseEntity.ok(updatedEmployee);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> deletedEmployee(@PathVariable("id") Long employeeId){
        employeeService.deletedEmployee(employeeId);
        return ResponseEntity.ok("Employee successfully deleted");
    }

}
