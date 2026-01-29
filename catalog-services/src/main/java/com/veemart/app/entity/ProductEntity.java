package com.veemart.app.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;


@Data
@Setter
@Getter
@Document(collection = "products")
public class ProductEntity {
    private int id;
    private String name;
    private String description;
    private float price;
    private float discountedPrice;
    private int quantity;
    @MongoId
    private String sku;
    private String quantityType;
    private String category;
    private String imageUrl;
    private String catalogName;
}

