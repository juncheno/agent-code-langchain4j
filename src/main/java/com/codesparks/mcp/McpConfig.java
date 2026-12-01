package com.codesparks.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.stdio.StdioMcpTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Configuration
public class McpConfig {

    @Bean
    McpClient mcpClient() throws IOException {
        Path baseDir = Path.of(System.getProperty("user.dir"), "cloned_repositories");
        Files.createDirectories(baseDir);

        McpTransport transport = StdioMcpTransport.builder()
                .command(List.of(
                        "npx", "-y",
                        "@modelcontextprotocol/server-filesystem",
                        baseDir.toString()
                        )
                )
                .logEvents(true)
                .build();

        return DefaultMcpClient.builder()
                .transport(transport)
                .build();
    }

    @Bean
    McpToolProvider mcpToolProvider(McpClient mcpClient) {
        return McpToolProvider.builder()
                .mcpClients(mcpClient)
                .filterToolNames(
                        "read_text_file", "read_multiple_files", "list_directory",
                        "directory_tree", "search_files"
                )
                .build();
    }

}
