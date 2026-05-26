package com.ecommerce.order.service;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.model.CartItem;
import com.ecommerce.order.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

//    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
//    private final UserRepository userRepository;

    public boolean addToCart(String userId, CartItemRequest request) {
        //Look for product
//        Optional<Product> productOct = productRepository.findById(request.getProductId());
//        if(productOct.isEmpty()){
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product not found");
//        }
//
//        Product product = productOct.get();

//        if(Boolean.FALSE.equals(product.getActive())){
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product is inactive can not be added to cart");
//        }

//        if(product.getStockQuantity() < request.getQuantity()){
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient stock available");
//        }
//
//        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
//        if(userOpt.isEmpty()){
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found");
//        }
//
//        User user = userOpt.get();

        CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());
        if(existingCartItem != null){
            //update the quantity
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        }
        else{
            //create a new
            CartItem cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItem.setTotalPrice(BigDecimal.valueOf(1000.00).multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, String productId) {
//        Optional<Product> productOct = productRepository.findById(productId);
//        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

        if(cartItem != null){
            cartItemRepository.delete(cartItem);
            return true;
        }
        return false;
    }

    public List<CartItem> getCart(String userId) {
//        List<CartItem> cartItems =  userRepository.findById(Long.valueOf(userId))
//                .map(cartItemRepository::findByUser)
//                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No User Found"));
//        if(cartItems.isEmpty()){
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No item in Cart");
//        }
        return cartItemRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
//        userRepository.findById(Long.valueOf(userId)).ifPresent(cartItemRepository::deleteByUser);
        cartItemRepository.deleteByUserId(userId);
    }
}
