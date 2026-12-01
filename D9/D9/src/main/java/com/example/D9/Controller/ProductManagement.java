package com.example.D9.Controller;
import java.util.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import com.example.D9.Model.Product;
@RestController 
@RequestMapping("/products")
public class ProductManagement {
    ArrayList<Product> products=new ArrayList<>();
    @GetMapping
    public ArrayList<Product> display(){
        return  products;
    }
    @GetMapping("/{id}")
    public String id(@PathVariable int id){
        for (Product p : products) {
            if (p.getId() == id) {
                return p.toString();
            }
        }

        return "Product Not Found";
    }
    @PostMapping
    public String add(@RequestBody Product product){
        products.add(product);
        return "Producted added successfully...";
    }
    @PutMapping("/{id}")
    public String update(@PathVariable  int id,@RequestBody Product product){
       for (Product p : products) {

            if (p.getId() == id) {

                p.setName(product.getName());
                p.setCategory(product.getCategory());
                p.setPrice(product.getPrice());

                return "Product Updated Successfully";
            }
        }

        return "Product Not Found";
    }
    @DeleteMapping("{id}")
    public String delete(@PathVariable int id){
        for (Product p : products) {

            if (p.getId() == id) {
                products.remove(p);
                return "Product Deleted Successfully";
            }
        }

        return "Product Not Found";
    }
}
