package com.payilagam.Thymeleaf.controller;

import com.payilagam.Thymeleaf.dto.EmployeeDTO;

import com.payilagam.Thymeleaf.entity.Employee;
import com.payilagam.Thymeleaf.repo.EmployeeRepository;
import com.payilagam.Thymeleaf.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/api/employees/")

public class FeatureController {
    private static final Logger logger = LoggerFactory.getLogger(FeatureController.class);

    @Autowired
    EmployeeService employeeService;

    @Autowired
    EmployeeRepository repo;



}
