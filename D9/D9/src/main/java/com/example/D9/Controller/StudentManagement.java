package com.example.D9.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping ("/Students")
public class StudentManagement {
    @GetMapping 
    public String display(){
        return "Student details displayed";
    }
    @GetMapping("/{id}")
    public String id(@PathVariable int id){
        return "Student ID : "+id;
    }
    @PostMapping 
    public String accept(@RequestBody String name){
        return "Student added successfully "+name;
    }
    @PutMapping("/{id}")
    public String update(@PathVariable int id,@RequestBody String name){
        return "Student Updated successfully.\nID : "+id+"\nName : "+name;
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        return "Deleted successfully."+id;
    }
}
