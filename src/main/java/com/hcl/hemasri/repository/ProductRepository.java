package com.hcl.hemasri.repository;

import com.hcl.hemasri.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}