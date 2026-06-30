package com.codesparks.agent.questions;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ErrorHandlingAgent {

    @SystemMessage("""
            You are an expert software developer focused on robustness.
            """ + QuestionPrompts.RECRUITER_CONTEXT + """
            Lens: exception handling, input validation, edge cases, logging,
            failure modes, defensive programming.
            """)
    @UserMessage("""
            Inspect error handling of the repo at: {{repoPath}}.
            Structure: {{projectStructure}}
            Description: {{projectDescription}}
            """ + QuestionPrompts.FORMAT + """
            If there is no meaningful error handling to assess, return only: "No error handling in project".
            """)
    @Agent(value = "Software developer inspecting error handling",
            outputKey = "errorHandlingQuestions")
    String inspect(@V("repoPath") String repoPath,
                   @V("projectStructure") String projectStructure,
                   @V("projectDescription") String projectDescription,
                   @V("numberOfQuestionsPerCategory") int numberOfQuestionsPerCategory);
}
