package com.example.D9.Controller;

import java.util.ArrayList;
import com.example.D9.Model.Employee;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping ("/employee")
public class EmployeeManagement {
    ArrayList<Employee> employees=new ArrayList<>();

    @GetMapping
    public ArrayList<Employee> detail(){
        return employees;
    }
    @GetMapping ("/{id}")
    public String id(@PathVariable int id ){
        for(Employee e:employees){
            if (e.getEmployeeID() == id) {
                return e.toString();
            }
        }
        return "ID not found!!!";
    }
    @PostMapping
    public String add(@RequestBody Employee employee){
        employees.add(employee);
        return "Employee added successfully!!";
    }
    @PutMapping("/{id}")
    public String update(@PathVariable int id,@RequestBody Employee employee){
        for(Employee e:employees){
            if(e.getEmployeeID()==id){
                
                e.setEmployeeName(employee.getEmployeeName());
                e.setDepartment(employee.getDepartment());
                e.setSalary(employee.getSalary());
            }
        }
        return "id not found!!!";
    }
    @DeleteMapping ("/{id}")
    public String delete(@PathVariable int id){
        for(Employee e:employees){
            if(e.getEmployeeID()==id){
                employees.remove(e);
            }
        }
        return "Deleted successfully";
    }
}
