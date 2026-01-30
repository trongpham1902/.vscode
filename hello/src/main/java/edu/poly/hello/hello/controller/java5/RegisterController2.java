package edu.poly.hello.hello.controller.java5;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import edu.poly.hello.hello.service.ParamService;

public class RegisterController2 {

    @Autowired
    ParamService paramService;

    @PostMapping("/account/register")
    public String register(@RequestParam("photo") MultipartFile photo) {

        File savedFile = paramService.save(photo, "/uploads");

        if (savedFile != null) {
            System.out.println("Đã lưu ảnh: " + savedFile.getName());
        }

        return "redirect:/account/login";
    }

}
