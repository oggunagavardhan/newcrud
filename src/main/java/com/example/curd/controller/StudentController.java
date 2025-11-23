package com.example.curd.controller;

import com.example.curd.model.StudentModel;
import com.example.curd.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new StudentModel());
        return "index";
    }

    @PostMapping("/save")
    public String save(StudentModel student) {
        service.save(student);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.get(id));
        model.addAttribute("students", service.getAll());
        return "index";
    }
}
