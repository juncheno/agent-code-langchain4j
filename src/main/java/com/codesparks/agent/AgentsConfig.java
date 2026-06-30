package com.codesparks.agent;

import com.codesparks.agent.questions.*;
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

// ------------ parallel questionsAgent -----------------------------------------------------------------------------
    @Bean
    public ArchitectureAgent architectureAgent() {
        return AgenticServices
                .agentBuilder(ArchitectureAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("architectureQuestions")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("ArchitectureAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public CodeQualityAgent codeQualityAgent() {
        return AgenticServices
                .agentBuilder(CodeQualityAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("codeQualityQuestions")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("CodeQualityAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public TestingAgent testingAgent() {
        return AgenticServices
                .agentBuilder(TestingAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("testingQuestions")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("TestingAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public ErrorHandlingAgent errorHandlingAgent() {
        return AgenticServices
                .agentBuilder(ErrorHandlingAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .outputKey("errorHandlingQuestions")
                .maxToolCallingRoundTrips(10)
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("ErrorHandlingAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public UntypedAgent parallelQuestionsAgent(ArchitectureAgent architectureAgent,
                                               CodeQualityAgent codeQualityAgent,
                                               TestingAgent testingAgent,
                                               ErrorHandlingAgent errorHandlingAgent) {
        return AgenticServices
                .parallelBuilder(UntypedAgent.class)
                .subAgents(architectureAgent, codeQualityAgent, testingAgent, errorHandlingAgent)
                .executor(Executors.newFixedThreadPool(4))
                .build();
    }

    @Bean
    public QuestionSelectorAgent questionSelectorAgent() {
        return AgenticServices
                .agentBuilder(QuestionSelectorAgent.class)
                .chatModel(chatModel)
                .outputKey("answer")
                .listener(new AgentListener() {
                    @Override
                    public void afterAgentInvocation(AgentResponse agentResponse) {
                        log.info("QuestionSelectorAgent: {}", agentResponse.output());
                    }
                })
                .build();
    }

    @Bean
    public MainAgent mainAgent(CloneRepoAgent cloneRepoAgent,
                               UntypedAgent parallelInitialProjectDescription,
                               UntypedAgent parallelQuestionsAgent,
                               QuestionSelectorAgent questionSelectorAgent
    ) {
        return AgenticServices
                .sequenceBuilder(MainAgent.class)
                .subAgents(cloneRepoAgent, parallelInitialProjectDescription, parallelQuestionsAgent, questionSelectorAgent)
                .outputKey("answer")
                .build();
    }

}
