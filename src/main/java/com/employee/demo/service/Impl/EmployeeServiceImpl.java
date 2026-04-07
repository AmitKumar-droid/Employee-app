package com.employee.demo.service.Impl;

import com.employee.demo.dto.EmployeeDto;
import com.employee.demo.entity.Employee;
import com.employee.demo.exception.ResourceNotFound;
import com.employee.demo.mapper.EmployeeMapper;
import com.employee.demo.repository.Employeerepository;
import com.employee.demo.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private Employeerepository employeerepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee= EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee =employeerepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeerepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("Employee is not present: " + employeeId));

        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees=employeerepository.findAll();

        return employees.stream().map((employee -> EmployeeMapper.mapToEmployeeDto(employee)))
                .collect(Collectors.toList());
    }


    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {

        Employee employee = employeerepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("Updated Employee not present: " + employeeId));

        // 🔹 Update fields
        employee.setFirstname(updatedEmployee.getFirstname());
        employee.setLastname(updatedEmployee.getLastname());
        employee.setEmail(updatedEmployee.getEmail());

        // 🔹 Save updated entity
        Employee savedEmployee = employeerepository.save(employee);

        // 🔹 Return DTO
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public void deletedEmployee(long employeeId) {
        Employee employee = employeerepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("Updated Employee not present: " + employeeId));
        employeerepository.deleteById(employeeId);
    }
}
