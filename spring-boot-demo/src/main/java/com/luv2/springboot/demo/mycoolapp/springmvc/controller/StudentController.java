package com.luv2.springboot.demo.mycoolapp.springmvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.luv2.springboot.demo.mycoolapp.springmvc.model.Student;

import jakarta.validation.Valid;



@Controller 
public class StudentController {

    @Value("${countries}") 
    private List<String> countries;

    @Value ("${languages}")
    private List<String> languages;

    @Value ("${operatingSystems}")
    private List<String> operatingSystems;

    //Call just before reaching to the controller appropiate method. 
    // add an initbinder ... to convert trim input strings
    // remove leading and trailing whitespace
    // resolve issue for our validation
    @InitBinder
    public void initBinder(WebDataBinder dataBinder) {
        dataBinder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

    private void loadRegisterationFormData(Model model) {
        model.addAttribute("countries", countries);
        model.addAttribute("languages", languages);
        model.addAttribute("operatingSystems", operatingSystems);
    }

    @GetMapping("/displayStudentRegisterationForm")
    public String displayStudentRegisterationForm(Model model) {
        model.addAttribute("student", new Student());
        loadRegisterationFormData(model);
        return "registerStudent-form";
    }

    @PostMapping("/registerStudent")
    public String registerStudent(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()) {
            loadRegisterationFormData(model);
            return "registerStudent-form";
        }
        return "registerStudent-result";
    }
}
