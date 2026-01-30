package edu.poly.hello.hello.controller.java5;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import edu.poly.hello.hello.model.java5.Staff;
import jakarta.validation.Valid;

@Controller
public class StaffController {

    @RequestMapping("/staff/create/form")
    public String createForm(Model model, @ModelAttribute("staff") Staff staff) {
        model.addAttribute("message", "Vui lòng nhập thông tin nhân viên!");
        return "/staff-create";
    }

    @RequestMapping("/staff/create/save")
    public String createSave(
            Model model,
            @Valid @ModelAttribute("staff") Staff staff,
            BindingResult result,
            @RequestParam("photo_file") MultipartFile photoFile
    ) {
        if (result.hasErrors()) {
            return "staff-create";
        }

        if (!photoFile.isEmpty()) {
            staff.setPhoto(photoFile.getOriginalFilename()); // dùng cái này
        }

        model.addAttribute("message", "Xin chào " + staff.getFullname());
        return "/staff-create";
    }

    @RequestMapping("/staff/detail")
    public String detail(Model model) {
        Staff staff = Staff.builder()
                .id("user@gmail.com")
                .fullname("nguyễn văn user")
                .level(2)
                .build();
        model.addAttribute("staff", staff);
        return "/staff-detail";
    }

    @RequestMapping("/staff/list")
    public String list(Model model) {
        List<Staff> list = List.of(
                Staff.builder().id("user1@gmail.com").fullname("nguyễn văn user1").level(0).build(),
                Staff.builder().id("user2@gmail.com").fullname("nguyễn văn user2").level(1).build(),
                Staff.builder().id("user3@gmail.com").fullname("nguyễn văn user3").level(2).build(),
                Staff.builder().id("user4@gmail.com").fullname("nguyễn văn user4").level(2).build(),
                Staff.builder().id("user5@gmail.com").fullname("nguyễn văn user5").level(1).build(),
                Staff.builder().id("user6@gmail.com").fullname("nguyễn văn user6").level(0).build()
        );

        model.addAttribute("list", list);
        // return "/list-controls";
        // return "/list-status";
        return "/staff-list";
    }
}
