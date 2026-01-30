package edu.poly.hello.hello.controller.assmjv5;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "assmjv5/login"; // trả thẳng login.html
    }

    @PostMapping("/login")
    public String doLogin() {
        // xử lý đăng nhập
        return "redirect:/home/index";
    }
}
