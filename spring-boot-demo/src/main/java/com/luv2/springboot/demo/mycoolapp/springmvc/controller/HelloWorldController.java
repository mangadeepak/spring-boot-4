package com.luv2.springboot.demo.mycoolapp.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;




@Controller 
public class HelloWorldController {

    //It will support both GET and POST method
    @RequestMapping("/showHelloWorldForm")
    public String showHelloWorldForm() {
        return "helloworld-form";
    }

    @RequestMapping("/processHelloWorldForm")
    public String processHelloWorldForm(HttpServletRequest request, Model model) {
        model.addAttribute("welcomeMessage", "Hello %s, welcome to the demo of Spring MVC!!!".formatted(request.getParameter("studentName").toUpperCase()));
        return "helloWorld-result";
    }


    @RequestMapping("/processHelloWorldFormV2")
    public String processHelloWorldFormV2(@RequestParam("studentName") String studentName, Model model) {
        model.addAttribute("welcomeMessage", "Hello %s, welcome to the demo of Spring MVC!!!".formatted(studentName.toUpperCase()));
        return "helloWorld-result";
    }


    @PostMapping("/processHelloWorldFormV3")
    public String processHelloWorldFormV3(@RequestParam("studentName") String studentName, Model model) {
        model.addAttribute("welcomeMessage", "Hello %s, welcome to the demo of Spring MVC!!!".formatted(studentName.toUpperCase()));
        return "helloWorld-result";
    }

}
