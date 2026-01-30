package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/customers")
public class RegisterController {

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    // public String register(
    //         Model model,
    //         @RequestParam("username") String username,
    //         @RequestParam("password") String password,
    //         @RequestParam("confirmPassword") String confirmPassword) {
    public String register(Model model, edu.poly.hello.hello.model.java5.registerModel registerModel) {
        model.addAttribute("username", registerModel.getUsername());
        model.addAttribute("password", registerModel.getPassword());
        model.addAttribute("confirmPassword", registerModel.getConfirmPassword());

        return "register";
    }

}
