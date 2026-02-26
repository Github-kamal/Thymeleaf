package com.payilagam.Thymeleaf.controller;

import com.payilagam.Thymeleaf.exception.EmployeeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EmployeeException.class)
    public String handleEmployeeException(EmployeeException e, RedirectAttributes redirectAttributes) {
        logger.error("EmployeeException occurred: {}", e.getMessage());
        redirectAttributes.addFlashAttribute("error", e.getMessage());
        return "redirect:/api/employees/";
    }

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(RuntimeException e, RedirectAttributes redirectAttributes) {
        logger.error("RuntimeException occurred: ", e);
        redirectAttributes.addFlashAttribute("error", "An error occurred: " + e.getMessage());
        return "redirect:/api/employees/";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model) {
        logger.error("Exception occurred: ", e);
        model.addAttribute("errorMessage", "An unexpected error occurred");
        model.addAttribute("errorDetails", e.getMessage());
        return "error";
    }
}
