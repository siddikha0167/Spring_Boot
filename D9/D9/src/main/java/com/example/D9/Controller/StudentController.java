package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
@RequestMapping ("/student")
public class StudentController {
    @GetMapping("/name")
    public String name(){
        return "Siddikha";
    }
    @GetMapping("/department")
    public String dept(){
        return "IT";
    }
   
}
