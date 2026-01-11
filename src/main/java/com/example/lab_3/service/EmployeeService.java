package com.example.lab_3.service;

import com.example.lab_3.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAll();
    EmployeeDTO getById(Long id);
    void create(EmployeeDTO employee);
    void update(EmployeeDTO employee);
    void deleteEmployee(Long id);
}
