package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/college")
public class CollegeController {
    @GetMapping("/college")
    public String name(){
        return "MTIET";
    }
    @GetMapping("/department")
    public String dept(){
        return "CSE";
    }
    @GetMapping ("/course")
    public String course(){
        return "Web Development";
    }
}
