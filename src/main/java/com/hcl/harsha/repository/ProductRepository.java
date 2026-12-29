package com.hcl.harsha.repository;

import com.hcl.harsha.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}