package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController 
public class WelcomeController {
    @GetMapping("/welcome")
    public String calling(){
        return "Welcome to Spring Boot Development..";
    }
    @GetMapping("/about")
    public String about(){
        return "Myself Siddikha,currently pursuing B-tech 3rd year,interested in web Development.";
    }
}
