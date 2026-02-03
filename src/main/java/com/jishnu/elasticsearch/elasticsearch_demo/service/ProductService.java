package com.jishnu.elasticsearch.elasticsearch_demo.service;

import com.jishnu.elasticsearch.elasticsearch_demo.entity.Product;
import com.jishnu.elasticsearch.elasticsearch_demo.repository.ESRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ESRepository esRepository;
    public  ProductService(ESRepository esRepository) {
        this.esRepository = esRepository;
    }

    public List<Product> searchByName(String name) {
        return esRepository.findByNameContaining(name);
    }
}
