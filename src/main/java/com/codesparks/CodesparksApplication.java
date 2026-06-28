package com.codesparks;

import dev.langchain4j.mcp.client.McpClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CodesparksApplication {

	public static void main(String[] args) {
		SpringApplication.run(CodesparksApplication.class, args);
	}

	@Bean
	CommandLineRunner logMcpTools(McpClient mcpClient) {
		return args -> {
			System.out.println("Available mcp tools: ");
			mcpClient.listTools().forEach(tool -> System.out.println(tool.name() + " - " + tool.description()));
		};
	}
}
