package com.java.mcp.shopping_cart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class ShoppingCartController {

    @GetMapping("/")
    public String getMessage(){
       return "Welcome to Java world";
    }
}
