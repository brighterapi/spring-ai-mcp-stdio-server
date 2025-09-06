package com.jug.jug_mcp_server;

import com.jug.jug_mcp_server.flight.FlightsTool;
import com.jug.jug_mcp_server.flight.HealthTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JugMcpServerApplication {
	public static void main(String[] args) {
		SpringApplication.run(JugMcpServerApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider toolCallbackProvider(FlightsTool flightsTool,
													 HealthTool healthTool) {
		return MethodToolCallbackProvider.builder()
				.toolObjects(flightsTool, healthTool)
				.build();
	}
}
