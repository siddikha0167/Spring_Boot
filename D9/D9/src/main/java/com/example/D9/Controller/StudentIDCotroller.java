package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController 
@RequestMapping("/Student")
public class StudentIDCotroller {
    @GetMapping("/student/{id}")
    public String id(@PathVariable int id){
        return "Student ID : " +id;
    }
}
