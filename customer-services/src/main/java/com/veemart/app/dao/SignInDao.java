package com.veemart.app.dao;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class SignInDao {
    private String mobileOrEmail;
    private String password;
}
