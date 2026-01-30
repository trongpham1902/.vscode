package edu.poly.hello.hello.controller.assmjv5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductController {

    @RequestMapping("/home/index22")
    public String showHome(Model model) {
        // 1. Giả lập dữ liệu items (vì bạn không dùng DB)
        List<Map<String, Object>> mockItems = new ArrayList<>();
        mockItems.add(Map.of("id", 1, "name", "iPhone 15", "price", 20000000, "image", "ip.jpg", "category", Map.of("name", "Mobile")));

        model.addAttribute("items", mockItems);

        // 2. CHỈ ĐỊNH RUỘT: Tên file là home (.html tự hiểu)
        model.addAttribute("view", "assmjv5/home.html");

        // 3. TRẢ VỀ KHUNG: Đường dẫn đến file myhome.html
        return "assmjv5/layout/layout";
    }

    @RequestMapping("/home/cart")
    public String showCart(Model model) {
        // 1. Giả lập dữ liệu items (vì bạn không dùng DB)
        List<Map<String, Object>> mockItems = new ArrayList<>();
        mockItems.add(Map.of("id", 1, "name", "iPhone 15", "price", 20000000, "image", "ip.jpg", "category", Map.of("name", "Mobile")));

        model.addAttribute("items", mockItems);

        // 2. CHỈ ĐỊNH RUỘT: Tên file là home (.html tự hiểu)
        model.addAttribute("view", "assmjv5/cart.html");

        // 3. TRẢ VỀ KHUNG: Đường dẫn đến file myhome.html
        return "assmjv5/layout/layout";
    }
}
