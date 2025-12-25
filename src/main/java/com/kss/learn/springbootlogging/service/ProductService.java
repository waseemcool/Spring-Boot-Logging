package com.kss.learn.springbootlogging.service;

import com.kss.learn.springbootlogging.entity.Product;
import com.kss.learn.springbootlogging.repository.ProductRepo;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductService {

    private final ProductRepo productRepo;

    //private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    public ProductService(ProductRepo productRepo) {
        System.out.println("ProductService Created");
        this.productRepo = productRepo;
    }

    public Product getProductById(Integer id) {
        System.out.println("getProductById Method");
        return productRepo.findById(id).get();
    }

    public Product addProduct(Product product) {
        System.out.println("addProduct Method");
        // Logging Levels - info, warn, error, debug and trace
        //logger.info("Adding Product in DB");
        //logger.warn("Adding Product in DB");
        //logger.error("Adding Product in DB");
        //logger.debug("Adding Product in DB"); // We want to enable the debug in the properties file
        //logger.trace("Adding Product in DB"); // We want to enable the trace in the properties file

        log.info("Adding Product in DB");
        log.warn("Adding Product in DB");
        log.error("Adding Product in DB");
        log.debug("Adding Product in DB"); // We want to enable the debug in the properties file
        log.trace("Adding Product in DB"); // We want to enable the trace in the properties file

        return productRepo.save(product);
    }
}