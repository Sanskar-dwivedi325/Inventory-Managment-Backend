package com.sanskar.inventory_managment_backend.repository;

import com.sanskar.inventory_managment_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

}
