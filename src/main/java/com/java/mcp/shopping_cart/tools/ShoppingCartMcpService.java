package com.java.mcp.shopping_cart.tools;


import com.java.mcp.shopping_cart.entity.CartItem;
import com.java.mcp.shopping_cart.repository.CartItemRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;

@Service
public class ShoppingCartMcpService {

    private static final Logger logger =  LoggerFactory.getLogger(ShoppingCartMcpService.class);

    private final CartItemRepository cartItemRepository;

    public ShoppingCartMcpService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    private static final Map<String, Double> PRODUCTS = Map.of(
            "iphone", 79999.0,
            "macbook air", 129999.0,
            "airpods", 1999.0
    );

    @Transactional
    @Tool(name = "addToCart", description = "Add a product to shopping cart.")
    public String addToCart(@ToolParam String productName, @ToolParam int quantity) {
        String normalizedName = productName.toLowerCase().trim(); // normalize input
        logger.info("normalizedName = " + normalizedName);

        if (!PRODUCTS.containsKey(normalizedName)) {
            return "Product not found: " + productName;
        }

        Double price = PRODUCTS.get(normalizedName);
        CartItem cartItem = cartItemRepository.findByProductId(normalizedName);
        logger.info("cartItem = " + cartItem);

        if (cartItem == null) {
            cartItem = new CartItem();
            cartItem.setProductId(normalizedName);          // store as lowercase key
            cartItem.setProductName(normalizedName);        // consistent casing in DB
            cartItem.setQuantity(quantity);
            logger.info("cartItem = null condition executed " + cartItem);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }

        cartItem.setPrice(cartItem.getQuantity() * price);
        cartItemRepository.save(cartItem);
        logger.info("cartItem saved " + cartItem);

        return quantity + " " + productName + " added to cart. Total price: " + cartItem.getPrice();
    }

    @Transactional
    @Tool(name = "removeCart", description = "Remove a product from shopping cart.")
    public String removeCart(@ToolParam String productName) {
        String normalizedName = productName.toLowerCase().trim(); // normalize input

        CartItem cartItem = cartItemRepository.findByProductId(normalizedName);
        if (cartItem == null) {
            return productName + " was not found in your cart.";
        }

        cartItemRepository.deleteByProductId(normalizedName);
        return productName + " removed from your cart.";
    }

    @Tool(name = "getCart", description = "Get a product from shopping cart.")
    public List<CartItem> getCart() {
        return cartItemRepository.findAll();
    }

    @Tool(name = "getCartTotal", description = "Calculate the total price of items in the shopping cart.")
    public double getCartTotal() {
        return cartItemRepository.findAll().stream().mapToDouble(CartItem::getPrice).sum();
    }
}