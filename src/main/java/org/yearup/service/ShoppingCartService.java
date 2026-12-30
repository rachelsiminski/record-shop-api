package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        ShoppingCart cart = new ShoppingCart();
        for (CartItem row : shoppingCartRepository.findByUserId(userId)) {
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(productService.getById(row.getProductId()));
            item.setQuantity(row.getQuantity());
            cart.add(item);
        }
        return cart;
    }

    // add additional methods here
    public void addProduct(int userId, int productId)
    {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (row == null) {
            row = new CartItem();
            row.setUserId(userId);
            row.setProductId(productId);
            row.setQuantity(1);
        } else {
            row.setQuantity(row.getQuantity() + 1);
        }
        shoppingCartRepository.save(row);
    }

    public void updateQuantity(int userId, int productId, int quantity) {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (row != null) {
            row.setQuantity(quantity);
            shoppingCartRepository.save(row);
        }
    }

    @Transactional
    public void clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
    }

}
