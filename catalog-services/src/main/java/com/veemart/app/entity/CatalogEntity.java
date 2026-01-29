package com.veemart.app.entity;


import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;


@Data
@Document(collection = "Catalog")
public class CatalogEntity {

    private String id;
    @MongoId
    private String name;
    private String description;
    private String tags;
}
