package edu.poly.hello.hello.controller.java5.lab6;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.poly.hello.hello.dao.lab6java5.ProductDAO;
import edu.poly.hello.hello.entity.lab6java5.Product;

@Controller
public class ProductController2 {

    @Autowired
    ProductDAO dao;

    @RequestMapping("/product/sort")
    public String sort(Model model,
            @RequestParam("field") Optional<String> field) {

        Sort sort = Sort.by(Direction.DESC, field.orElse("price"));

        List<Product> items = dao.findAll(sort);

        model.addAttribute("items", items);
        model.addAttribute("field", field.orElse("price").toUpperCase());

        return "lab6/sort";
    }

    @RequestMapping("/product/page")
    public String paginate(Model model,
            @RequestParam("p") Optional<Integer> p) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page = dao.findAll(pageable);
        model.addAttribute("page", page);
        return "lab6/page";
    }
}
