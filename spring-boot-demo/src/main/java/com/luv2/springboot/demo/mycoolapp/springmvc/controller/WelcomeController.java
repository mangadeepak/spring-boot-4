package com.luv2.springboot.demo.mycoolapp.springmvc.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller 
public class WelcomeController {


    @GetMapping("/welcome")
    public String sayHello(Model model) {
        model.addAttribute("dateNTime", LocalDateTime.now());
        return "welcome";
    }

}
