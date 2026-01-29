package com.veemart.app.service;

import com.veemart.app.dto.ProductDto;
import com.veemart.app.entity.CartProductsIds;
import com.veemart.app.entity.ProductEntity;
import com.veemart.app.entity.SessionEntity;
import com.veemart.app.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SessionService {
    @Autowired
    private SessionRepository sessionRepository;
    @Autowired
    private ProductService productService;

    @Transactional
    public List<String> updateCartProductIds(int sessionID, String cartProductIDs) {
        Optional<SessionEntity> sessionEntity = sessionRepository.findById(sessionID);
          List<String> cartProductIds = new ArrayList<>();
        if (sessionEntity.isPresent()) {
            SessionEntity session = sessionEntity.get();
            List<String> cart = session.getCartProductsIds();
            cart.add(cartProductIDs);
            session.setCartProductsIds(cart);
            sessionRepository.save(session);
            cartProductIds= session.getCartProductsIds();
        }else{
            cartProductIds=sessionEntity.get().getCartProductsIds();
        }
        return cartProductIds;
    }

    @Transactional
    public void updateWishListProductIds(int customerID, String wishListProductIDs) {
        Optional<SessionEntity> sessionEntity = sessionRepository.findById(customerID);


        if (sessionEntity.isPresent()) {
            SessionEntity session = sessionEntity.get();
            List<String> wishList = session.getWishListIds();
            wishList.add(wishListProductIDs);
            session.setWishListIds(wishList);
            sessionRepository.save(session);
        }
    }

    @Transactional
    public void updateOrderedProductIds(int customerID, String orderedProductIDs) {
        Optional<SessionEntity> sessionEntity = sessionRepository.findById(customerID);

        if (sessionEntity.isPresent()) {
            SessionEntity session = sessionEntity.get();
            List<String> orderedProducts =session.getOrderIds();
            orderedProducts.add(orderedProductIDs);
            session.setOrderIds(orderedProducts);
            sessionRepository.save(session);
        }
    }

    public List<ProductDto> getCartProducts(int customerID) {
        Optional<SessionEntity> sessionEntity = sessionRepository.findById(customerID);
        List<ProductDto> productDtoList = new ArrayList<ProductDto>();
        if (sessionEntity.isPresent()) {
            SessionEntity session = sessionEntity.get();
            List<String> cartProductsIds = session.getCartProductsIds();
            if (cartProductsIds != null) {
                for (String cartProductId : cartProductsIds) {
                    ProductDto productDto = productService.getProduct(cartProductId);
                    productDtoList.add(productDto);
                }

            } else {
                throw new RuntimeException("Cart is Empty");
            }
        } else {
            throw new RuntimeException("Session is Empty");
        }
        return productDtoList;
    }

    public List<ProductDto> getwishListProducts(int customerID) {
        Optional<SessionEntity> sessionEntity = sessionRepository.findById(customerID);
        List<ProductDto> productDtoList = new ArrayList<ProductDto>();
        if (sessionEntity.isPresent()) {
            SessionEntity session = sessionEntity.get();
            List<String> wishListIds = session.getWishListIds();
            if (wishListIds != null) {
                for (String wishListProductId : wishListIds) {
                    ProductDto productDto = productService.getProduct(wishListProductId);
                    productDtoList.add(productDto);
                }

            } else {
                throw new RuntimeException("wishList is Empty");
            }
        } else {
            throw new RuntimeException("Session is Empty");
        }
        return productDtoList;
    }

}
