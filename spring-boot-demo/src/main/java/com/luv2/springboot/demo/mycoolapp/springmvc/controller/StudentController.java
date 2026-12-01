package com.luv2.springboot.demo.mycoolapp.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.luv2.springboot.demo.mycoolapp.springmvc.model.Student;



@Controller 
public class StudentController {

    @GetMapping("/displayRegisterStudentForm")
    public String displayRegisterStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "registerStudent-form";
    }

    @PostMapping("/registerStudent")
    public String registerStudent(@ModelAttribute("student") Student student) {
        return "registerStudent-result";
    }
    
    

}
