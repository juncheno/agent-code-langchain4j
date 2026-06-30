package com.codesparks.agent.questions;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface TestingAgent {

    @SystemMessage("""
            You are an expert software developer specialized in testing.
            """ + QuestionPrompts.RECRUITER_CONTEXT + """
            Lens: presence and quality of tests, unit vs integration, mocking,
            coverage, edge cases, testability of the production code.
            """)
    @UserMessage("""
            Inspect the testing approach of the repo at: {{repoPath}}.
            Structure: {{projectStructure}}
            Description: {{projectDescription}}
            """ + QuestionPrompts.FORMAT + """
            If there are no tests in the project at all, return only: "No tests in project".
            """)
    @Agent(value = "Software developer inspecting tests",
            outputKey = "testingQuestions")
    String inspect(@V("repoPath") String repoPath,
                   @V("projectStructure") String projectStructure,
                   @V("projectDescription") String projectDescription,
                   @V("numberOfQuestionsPerCategory") int numberOfQuestionsPerCategory);
}
