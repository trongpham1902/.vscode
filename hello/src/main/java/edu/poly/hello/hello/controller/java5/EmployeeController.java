package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import edu.poly.hello.hello.model.java5.Employee;

@Controller
@RequestMapping("employees")
public class EmployeeController {

    @RequestMapping("/search")
    public String search(Model model) {

        return "employees/search";
    }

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
