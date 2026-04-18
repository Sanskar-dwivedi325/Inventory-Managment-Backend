package com.sanskar.inventory_managment_backend.controllers;


import com.sanskar.inventory_managment_backend.entity.Product;
import com.sanskar.inventory_managment_backend.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {


    @Autowired
    private ProductServices productServices;
    @GetMapping("/products")
    public List<Product> getProduct(){
        return productServices.getAll();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product){
       return productServices.create(product);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id,@RequestBody Product product){
        return productServices.update(id,product);
    }

    @DeleteMapping("/products/{id}")
    public String Delete(@PathVariable int id){

        productServices.delete(id);
        return "Deleted Successfully";
    }
}
