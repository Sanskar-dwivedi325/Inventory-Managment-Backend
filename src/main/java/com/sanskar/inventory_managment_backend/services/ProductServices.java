package com.sanskar.inventory_managment_backend.services;


import com.sanskar.inventory_managment_backend.entity.Product;
import com.sanskar.inventory_managment_backend.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServices {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAll() {
        return productRepo.findAll();
    }


    public Product create(Product product) {
        return productRepo.save(product);
    }

    public Product update(int id,Product p) {
        Product product = productRepo.findById(id).orElseThrow(()-> new RuntimeException("no user found"));
        product.setQuantity(p.getQuantity());

       return productRepo.save(product);
    }

    public void delete(int id) {
        Product product = productRepo.findById(id).orElseThrow(()-> new RuntimeException("no user found"));
        productRepo.delete(product);

    }
}
