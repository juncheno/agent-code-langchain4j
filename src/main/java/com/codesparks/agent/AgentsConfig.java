package com.codesparks.agent;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.observability.AgentListener;
import dev.langchain4j.agentic.observability.AgentResponse;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.model.chat.ChatModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Executors;

@Slf4j
@Configuration
public class AgentsConfig {
    private final ChatModel chatModel;
    private final McpToolProvider mcpToolProvider;

    public AgentsConfig(ChatModel chatModel, McpToolProvider mcpToolProvider) {
        this.chatModel = chatModel;
        this.mcpToolProvider = mcpToolProvider;
    }

    // ------------------------- parallel workflow - initial Project Description ----------------------------------
    @Bean
    public ProjectStructureAgent projectStructureAgent() {
        return AgenticServices
                .agentBuilder(ProjectStructureAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("projectStructure")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("ProjectStructureAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public ProjectDescriptionAgent projectDescriptionAgent() {
        return AgenticServices
                .agentBuilder(ProjectDescriptionAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("projectDescription")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("ProjectDescriptionAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public UntypedAgent parallelInitialProjectDescription(
            ProjectDescriptionAgent projectDescriptionAgent,
            ProjectStructureAgent projectStructureAgent
    ) {
        return AgenticServices
                .parallelBuilder(UntypedAgent.class)
                .subAgents(projectDescriptionAgent, projectStructureAgent)
                .executor(Executors.newFixedThreadPool(2))
                .build();
    }

    // -----------------------------------------------------------------------------------------------------------

    @Bean
    public MainAgent mainAgent(CloneRepoAgent cloneRepoAgent) {
        return AgenticServices
                .sequenceBuilder(MainAgent.class)
                .subAgents(cloneRepoAgent)
                .outputKey("answer")
                .build();
    }

}
