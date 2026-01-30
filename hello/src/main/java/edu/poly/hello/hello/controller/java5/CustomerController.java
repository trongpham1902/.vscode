package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CustomerController {

    @GetMapping("/customers/hello")
    @ResponseBody
    public String hello(@RequestParam("name") String name) {
        return "Hello, Customer! Your name is " + name;
    }

    @GetMapping("/customers/welcome/{name}")
    @ResponseBody
    public String welcome(@PathVariable("name") String name) {
        return "Welcome to the customer Portal, " + name + "!";
    }

}
