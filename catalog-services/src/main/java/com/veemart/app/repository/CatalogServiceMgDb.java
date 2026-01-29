package com.veemart.app.repository;

import com.veemart.app.entity.CatalogEntity;
import com.veemart.app.service.CatalogService;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import javax.xml.catalog.Catalog;
@Repository
public interface CatalogServiceMgDb extends MongoRepository<CatalogEntity, String> {
}
