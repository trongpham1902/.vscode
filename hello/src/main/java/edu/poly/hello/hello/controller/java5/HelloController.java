package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/hello")
    public String hello(Model model) {
        model.addAttribute("message", "Hello, World! This is a Spring Boot application");
        model.addAttribute("title", "Hello spring boot");
        model.addAttribute("name", "cat");
        return "hello/hello";
    }
}
