package com.veemart.app.controller;

import com.veemart.app.dto.ProductDto;
import com.veemart.app.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/session")
public class SessionController {
    @Autowired
    private SessionService sessionService;

    @RequestMapping(path = "/cart/{customerId}/{cartProductId}", method = RequestMethod.PUT)
    public List<String> updateCartIds(@PathVariable("customerId") int customerId, @PathVariable("cartProductId") String cartProductId) {
        return sessionService.updateCartProductIds(customerId, cartProductId);
    }

    @RequestMapping(path = "/fav/{customerId}/{wishListProductId}", method = RequestMethod.PUT)
    public void updateWishListIds(@PathVariable("customerId") int customerId, @PathVariable("wishListProductId") String wishListProductId) {
        sessionService.updateWishListProductIds(customerId, wishListProductId);
    }

    @RequestMapping(path = "/order/{customerId}/{orderProductId}", method = RequestMethod.PUT)
    public void updateorderIds(@PathVariable("customerId") int customerId, @PathVariable("orderProductId") String orderProductId) {
        sessionService.updateOrderedProductIds(customerId, orderProductId);
    }

    @RequestMapping(path = "/cart/product/{customerId}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProductDto> getCartProducts(@PathVariable("customerId") int customerId) {
        return sessionService.getCartProducts(customerId);
    }

    @RequestMapping(path = "/fav/product/{customerId}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProductDto> getwishListProducts(@PathVariable("customerId") int customerId) {
        return sessionService.getwishListProducts(customerId);
    }
}
