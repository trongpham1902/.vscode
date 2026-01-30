package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import edu.poly.hello.hello.model.java5.Student;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/create")
    public String create(Model model) {
        Student student = Student
                .builder()
                .id("PH001")
                .name("Nguyen Van A")
                .email("nguyenvana@example.com")
                .build();
        model.addAttribute("student", student);
        return "student/create";
    }

    @PostMapping("/create")
    public String create(Model model, @Valid Student student, BindingResult result) {
        if (result.hasErrors()) {

            return "student/create";
        }
        model.addAttribute("student", student);
        model.addAttribute("message", "student created successfully! ID: " + student.getId());
        return "student/create";
    }

}
