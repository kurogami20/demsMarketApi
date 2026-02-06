package com.demsMarket.api.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.demsMarket.api.model.product;

@Repository
public interface productRepository extends CrudRepository<product, Long> {
    
}