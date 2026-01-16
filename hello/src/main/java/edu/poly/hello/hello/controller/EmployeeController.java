package edu.poly.hello.hello.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import edu.poly.hello.hello.model.Employee;

@Controller
@RequestMapping("employees")
public class EmployeeController {

    @RequestMapping("/list")
    public String display(Model model) {
        model.addAttribute("message", "Employee List");
        model.addAttribute("address", "137 Nguyen Thi Thap");
        model.addAttribute("url", "/employees/list");
        var employee = Employee.builder()
                .id("E001")
                .name("John Doe")
                .build();
        model.addAttribute("employee", employee);
        return "employees/list";
    }

}
