package com.payilagam.Thymeleaf.service;

import com.payilagam.Thymeleaf.dto.EmployeeDTO;
import com.payilagam.Thymeleaf.entity.AddressDetails;
import com.payilagam.Thymeleaf.entity.Employee;
import com.payilagam.Thymeleaf.exception.EmployeeException;
import com.payilagam.Thymeleaf.repo.AddressDetailsRepository;
import com.payilagam.Thymeleaf.repo.EmployeeRepository;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    AddressDetailsRepository addressDetailsRepository;

    // Dashboard statistics
    public long getTotalCount() {
        return employeeRepository.count();
    }

    public long getDeptCount(String department) {
        return employeeRepository.countByDept(department);
    }

    public long getRecentJoins() {
        LocalDateTime monthAgo = LocalDateTime.now().minusMonths(1);
        return employeeRepository.countByJoinDateAfter(monthAgo);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Create new employee with address
    public Employee createEmployee(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDob(dto.getDob());
        employee.setDept(dto.getDept());
        employee.setRole(dto.getRole());
        employee.setJoinDate(LocalDateTime.now());

        // Save employee first
        Employee savedEmployee = employeeRepository.save(employee);

        // Create and save address if provided
        if (dto.getStreet() != null && !dto.getStreet().isEmpty()) {
            AddressDetails address = new AddressDetails();
            address.setEmployee(savedEmployee);
            address.setStreet(dto.getStreet());
            address.setCity(dto.getCity());
            address.setState(dto.getState());
            address.setPostalCode(dto.getPostalCode());
            address.setCountry(dto.getCountry());
            addressDetailsRepository.save(address);
            savedEmployee.setAddressDetails(address);
        }

        return savedEmployee;
    }

    // Update employee with address
    public Employee updateEmployee(Long id, EmployeeDTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));

        employee.setName(dto.getName());
        employee.setDob(dto.getDob());
        employee.setDept(dto.getDept());
        employee.setRole(dto.getRole());

        Employee updatedEmployee = employeeRepository.save(employee);

        // Update or create address
        AddressDetails address = employee.getAddressDetails();
        if (address == null) {
            address = new AddressDetails();
            address.setEmployee(updatedEmployee);
        }

        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        address.setCountry(dto.getCountry());

        addressDetailsRepository.save(address);
        updatedEmployee.setAddressDetails(address);

        return updatedEmployee;
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));
        employeeRepository.delete(employee);
    }
    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));
    }

    public void saveExcelData(MultipartFile file) throws IOException {
        try (InputStream is = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            List<Employee> employeeList = new ArrayList<>();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Employee emp = new Employee();
                emp.setName(getCellValueAsString(row.getCell(0)));

                Cell dobCell = row.getCell(1);
                if (DateUtil.isCellDateFormatted(dobCell)) {
                    emp.setDob(String.valueOf(dobCell.getLocalDateTimeCellValue().toLocalDate()));
                }

                emp.setDept(getCellValueAsString(row.getCell(2)));
                emp.setRole(getCellValueAsString(row.getCell(3)));

                employeeList.add(emp);
            }

            employeeRepository.saveAll(employeeList);
        }
    }

    // Helper to safely extract String values regardless of cell type
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> "";
        };
    }
}


