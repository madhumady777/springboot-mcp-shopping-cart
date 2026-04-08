package com.java.mcp.shopping_cart;


import com.java.mcp.shopping_cart.tools.ShoppingCartMcpService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication(scanBasePackages = "com.java.mcp.shopping_cart")
public class ShoppingCartApplication {

	public static void main(String[] args) {
		//System.out.println("Welcome to Java Application");
		SpringApplication.run(ShoppingCartApplication.class, args);
	}

	@Bean
	public List<ToolCallback> shoppingCartToolCallback(ShoppingCartMcpService cartMcpService){
		return List.of(ToolCallbacks.from(cartMcpService));

	}

}
