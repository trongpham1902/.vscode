package edu.poly.hello.hello.controller.java5;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/home/index")
    public String index() {
        return "layoutslab4/home";
    }

    @RequestMapping("/home/about")
    public String about() {
        return "layoutslab4/about";
    }
}
