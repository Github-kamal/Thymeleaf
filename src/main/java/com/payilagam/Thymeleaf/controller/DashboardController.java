package com.payilagam.Thymeleaf.controller;

import com.payilagam.Thymeleaf.dto.EmployeeDTO;
import com.payilagam.Thymeleaf.entity.Employee;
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
@RequestMapping("/api/employees")
public class DashboardController {
    private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("totalEmployees", employeeService.getTotalCount());
        model.addAttribute("itCount", employeeService.getDeptCount("IT"));
        model.addAttribute("hrCount", employeeService.getDeptCount("HR"));
        model.addAttribute("recentJoins", employeeService.getRecentJoins());
        return "dashboard"; // Save as dashboard.html
    }

    @GetMapping("/new")
    public String index(Model model)
    {
        logger.info("reached index method");
        //model.addAllAttribute;
        model.addAttribute("employee", new EmployeeDTO());
        return "add-employee";
    }



    @PostMapping("/new")
    public String createEmployee(@ModelAttribute @Valid EmployeeDTO employee,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-employee"; // Return form with errors
        }

        // Save employee to database
        try {
            Employee savedEmployee = employeeService.createEmployee(employee);
            model.addAttribute("message", "Employee created successfully!");
            model.addAttribute("employee", new EmployeeDTO());
            logger.info("Employee saved successfully with ID: " + savedEmployee.getId());
        } catch (Exception e) {
            model.addAttribute("error", "Failed to create employee: " + e.getMessage());
            logger.error("Error saving employee", e);
            return "add-employee";
        }

        return "redirect:/api/employees/";

    }

    // Route to Edit Employee page
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        // CALL THE SERVICE METHOD HERE
        Employee employee = employeeService.getEmployeeById(id);

        // Add the result to the model so the next page can see it
        model.addAttribute("employee", employee);

        // Return the name of your edit HTML file (e.g., edit-employee.html)
        return "edit-employee";
    }

    //Edit Employee Imp
        @PostMapping("/{id}/update")
    public String updateEmployee(@PathVariable Long id, @ModelAttribute("employee") EmployeeDTO dto) {
        employeeService.updateEmployee(id, dto);
        // Redirect back to the list view after a successful update
        return "redirect:/api/employees/";
    }

    // Delete Employee Imp
    @GetMapping("/{id}/delete")
    public String deleteemployee(@PathVariable Long id)

    {
        employeeService.deleteEmployee(id);
        return "redirect:/api/employees/";
    }

    @GetMapping("/upload")
    public String uploademployee()

    {
        return "upload-employee";
    }

    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Please select a file to upload.");
            return "redirect:/api/employees/";
        }

        try {
            // Call your service to parse Excel and save to Database
            employeeService.saveExcelData(file);
            redirectAttributes.addFlashAttribute("message", "Success: Employees imported successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Error: " + e.getMessage());
        }

        return "redirect:/api/employees/";
    }


}
