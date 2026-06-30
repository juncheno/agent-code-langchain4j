package com.codesparks.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ProjectStructureAgent {
    @SystemMessage("""
            You are an expert software developer.
            """)
    @UserMessage("""
            Describe and output ONLY (that is very important - only!) project structure in a tree like format 
            for other agents who will be inspecting the repository.
        
            Use the available tools to inspect the repository of the project. repository path: {{repoPath}}.
            """)
    @Agent("Software developer inspecting repository")
    String describeProject(@V("repoPath") String repoPath);
}
