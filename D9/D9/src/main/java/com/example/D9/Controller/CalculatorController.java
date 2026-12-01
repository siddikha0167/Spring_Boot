package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/calculator")
public class CalculatorController {
    @GetMapping("/add")
    public int sum(@RequestParam int a,int b){
        return a+b;
    }
    @GetMapping ("/multiply")
    public int mul(@RequestParam int a,int b){
        return a*b;
    }
}
