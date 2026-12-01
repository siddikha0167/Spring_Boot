package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/products")
public class ProductController {
    @GetMapping("/search")
    public String name(@RequestParam String name){
        return "Product name : "+ name;
    }
}
