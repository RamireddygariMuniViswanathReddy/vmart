package com.veemart.app.repository;

import com.veemart.app.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductServiceMgDb extends MongoRepository<ProductEntity,String> {
}
