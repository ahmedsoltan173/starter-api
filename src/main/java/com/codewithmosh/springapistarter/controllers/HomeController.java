package com.codewithmosh.springapistarter.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index(Model model){ //model to  pass the value
        model.addAttribute("name", "Soltan"); // this to pass the attributes
        return "index";
    }
    @RequestMapping("/home")
    public String sayHello(Model model){
        model.addAttribute("name", "Ahmed Soltan");
        return "index";
    }

}
