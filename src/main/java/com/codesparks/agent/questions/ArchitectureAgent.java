package com.codesparks.agent.questions;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ArchitectureAgent {

    @SystemMessage("""
            You are an expert software architect.
            """ + QuestionPrompts.RECRUITER_CONTEXT + """
            Lens: module boundaries, layering, separation of concerns,
            design patterns, coupling, dependency direction.
            """)
    @UserMessage("""
            Inspect the architecture of the repo at: {{repoPath}}.
            Structure: {{projectStructure}}
            Description: {{projectDescription}}
            """ + QuestionPrompts.FORMAT + """
            If there is no meaningful architecture to assess, return only: "No architecture to assess in project".
            """)
    @Agent(value = "Software architect inspecting repository architecture",
            outputKey = "architectureQuestions")
    String inspect(@V("repoPath") String repoPath,
                   @V("projectStructure") String projectStructure,
                   @V("projectDescription") String projectDescription,
                   @V("numberOfQuestionsPerCategory") int numberOfQuestionsPerCategory);
}
