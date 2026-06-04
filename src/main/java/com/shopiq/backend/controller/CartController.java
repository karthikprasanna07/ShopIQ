package com.shopiq.backend.controller;

import com.shopiq.backend.dto.CartResponse;
import com.shopiq.backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    // GET /api/cart?email=karthik@shopiq.com
    @GetMapping
    public ResponseEntity<CartResponse> getCart(@RequestParam String email) {
        return ResponseEntity.ok(cartService.getCart(email));
    }

    // POST /api/cart/add?email=karthik@shopiq.com&productId=1&quantity=2
    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(
            @RequestParam String email,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        return ResponseEntity.ok(cartService.addToCart(email, productId, quantity));
    }

    // DELETE /api/cart/remove/1?email=karthik@shopiq.com
    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<CartResponse> removeFromCart(
            @RequestParam String email,
            @PathVariable Long cartItemId) {
        return ResponseEntity.ok(cartService.removeFromCart(email, cartItemId));
    }

    // DELETE /api/cart/clear?email=karthik@shopiq.com
    @DeleteMapping("/clear")
    public ResponseEntity<String> clearCart(@RequestParam String email) {
        cartService.clearCart(email);
        return ResponseEntity.ok("Cart cleared");
    }
}