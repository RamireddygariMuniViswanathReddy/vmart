package com.veemart.app.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.List;
@Data
@Document(collection = "session")
public class SessionEntity {
   // private String sessionId;
    private String sessionStatus;
    @MongoId
    private int customerId;
    private List<String> cartProductsIds;
    private List<String> wishListIds;
    private List<String> orderIds;
}
