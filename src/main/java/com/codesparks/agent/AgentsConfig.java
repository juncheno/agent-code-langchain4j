package com.codesparks.agent;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentsConfig {
    private final ChatModel chatModel;
    private final McpToolProvider mcpToolProvider;

    public AgentsConfig(ChatModel chatModel, McpToolProvider mcpToolProvider) {
        this.chatModel = chatModel;
        this.mcpToolProvider = mcpToolProvider;
    }

    @Bean
    public InspectCodeAgent inspectCodeAgent() {
        return AgenticServices
                .agentBuilder(InspectCodeAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .maxToolCallingRoundTrips(10)
                .outputKey("answer")
                .build();
    }

    @Bean
    public MainAgent mainAgent(CloneRepoAgent cloneRepoAgent, InspectCodeAgent inspectCodeAgent) {
        return AgenticServices
                .sequenceBuilder(MainAgent.class)
                .subAgents(cloneRepoAgent, inspectCodeAgent)
                .outputKey("answer")
                .build();
    }

}
