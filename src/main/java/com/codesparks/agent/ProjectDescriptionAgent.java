package com.codesparks.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ProjectDescriptionAgent {
    @SystemMessage("""
            You are an expert software developer.
            """)
    @UserMessage("""
            Briefly describe what the project is and what it tries to solve. Do not output anything else.
            Especially, don't sum up what you have written at the end.
        
            Use the available tools to inspect the repository of the project. repository path: {{repoPath}}.
            """)
    @Agent("Software developer inspecting repository")
    String describeProject(@V("repoPath") String repoPath);
}

