package edu.poly.hello.hello.controller.java5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import edu.poly.hello.hello.service.CompanyService;
import edu.poly.hello.hello.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private CompanyService companyService;

    @GetMapping("/user")
    @ResponseBody
    public String getUser() {
        return userService.getUserInfo();
    }

    @GetMapping("/company")
    @ResponseBody
    public String getCompany() {
        return companyService.getCompanyInfo();
    }
}
