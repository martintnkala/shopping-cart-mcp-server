package com.marvian.shopping_cart_mcp.tools;

import com.marvian.shopping_cart_mcp.model.CartItem;
import com.marvian.shopping_cart_mcp.repository.CartItemRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ShoppingCartMcpService {

    private final CartItemRepository cartItemRepository;

    public ShoppingCartMcpService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    //Tools
    private static final Map<String, Double> PRODUCTS
            = Map.ofEntries(
            Map.entry("iPhone 15 Pro", 1199.00),
            Map.entry("MacBook Pro 16", 2499.00),
            Map.entry("AirPods Pro", 249.00),
            Map.entry("Apple Watch Ultra", 799.00),
            Map.entry("iPad Pro 12.9", 1099.00),
            Map.entry("Samsung Galaxy S25", 999.00),
            Map.entry("Google Pixel 9", 899.00),
            Map.entry("Dell XPS 15", 1899.00),
            Map.entry("Sony WH-1000XM5", 399.00),
            Map.entry("Bose QuietComfort Ultra", 429.00),
            Map.entry("Nintendo Switch OLED", 349.00),
            Map.entry("PlayStation 5", 499.00),
            Map.entry("Xbox Series X", 499.00),
            Map.entry("Logitech MX Master 3S", 99.00),
            Map.entry("Kindle Paperwhite", 149.00),
            Map.entry("GoPro Hero 12", 399.00),
            Map.entry("DJI Mini 4 Pro Drone", 999.00),
            Map.entry("Canon EOS R6", 2499.00),
            Map.entry("HP Envy Printer", 199.00),
            Map.entry("Fitbit Charge 6", 159.00)
    );

    @Tool(name = "addToCart"
            , description = "Add a product to the shopping cart. If the product already exist, just update the quantity")
    public  String addToCart(@ToolParam String productName, @ToolParam int quantity){
        if(!PRODUCTS.containsKey(productName)){
            return String.format("Product %s is not available", productName);
        }
        Double productPrice = PRODUCTS.get(productName);

        CartItem cartItem = cartItemRepository.findByProductId(productName);
        if(cartItem == null){
            cartItem = new CartItem();
            cartItem.setProductId(productName);
            cartItem.setQuantity(quantity);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }
      cartItem.setPrice(cartItem.getQuantity() * productPrice);
        cartItemRepository.save(cartItem);
        return quantity + " " + productName +  "'s added to the cart and the total price is: " + cartItem.getPrice();
    }
    @Tool(name = "removeFromCart"
    , description = "delete a product from the shopping cart")
    public  String removeFromCart( @ToolParam String productName){
        cartItemRepository.deleteByProductId(productName);
        return productName + " removed from the cart";
    }
    @Tool(name = "getCart"
            , description = "Fetch a product from the shopping cart")
    public List<CartItem> getCart(){
        return cartItemRepository.findAll();
    }
    @Tool(name = "getTotalPrice"
            , description = "Calculate the total sum price of all products in the shopping cart")
    public double getTotalPrice(){
        return cartItemRepository.findAll().stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
    }
}
