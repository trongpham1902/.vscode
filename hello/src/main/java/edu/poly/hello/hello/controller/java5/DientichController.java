package edu.poly.hello.hello.controller.java5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/dientich")
public class DientichController {

    @Autowired
    HttpServletRequest request;

    @RequestMapping("/form")
    public String form() {
        return "dientich";
    }

    @RequestMapping(value = "/calc", method = RequestMethod.POST)
    public String login(Model model) {
        double length = Double.parseDouble(request.getParameter("length"));
        double width = Double.parseDouble(request.getParameter("width"));

        double area = length * width;
        double perimeter = (length + width) * 2;

        model.addAttribute("area", area);
        model.addAttribute("perimeter", perimeter);
        return "dientich";
    }
}
