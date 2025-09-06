package com.jug.jug_mcp_server.flight;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class HealthTool {

    @Tool(name = "ping", description = "Health check for the MCP server")
    public String ping() {
        return "pong";
    }

    @Tool(name = "about", description = "Describe this server's purpose")
    public String about() {
        return "Spring AI MCP demo server exposing static flight tools.";
    }
}
