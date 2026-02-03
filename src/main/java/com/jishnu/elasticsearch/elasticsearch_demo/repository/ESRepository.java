package com.jishnu.elasticsearch.elasticsearch_demo.repository;

import com.jishnu.elasticsearch.elasticsearch_demo.entity.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ESRepository extends ElasticsearchRepository<Product, String> {

    List<Product> findByNameContaining(String name);
}
