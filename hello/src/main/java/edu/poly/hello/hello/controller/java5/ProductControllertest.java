package edu.poly.hello.hello.controller.java5;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import edu.poly.hello.hello.model.java5.Product;

@Controller
public class ProductControllertest {

    @GetMapping("/product/form")
    public String form(Model model) {
        Product p = new Product();
        p.setName("iPhone 30");
        p.setPrice(5000.0);
        model.addAttribute("item", p);
        return "product/form";
    }

    @PostMapping("/product/save")
    public String save(Product p, Model model) {
        model.addAttribute("name", p.getName());
        model.addAttribute("price", p.getPrice());
        return "product/form";
    }

    @ModelAttribute("items")
    public List<Product> getItems() {
        return Arrays.asList(
                new Product("A", 1.0),
                new Product("B", 12.0)
        );
    }
}
