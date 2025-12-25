package com.kss.learn.springbootlogging.repository;

import com.kss.learn.springbootlogging.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
