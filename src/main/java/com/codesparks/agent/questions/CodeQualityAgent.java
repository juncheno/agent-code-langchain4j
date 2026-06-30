package com.codesparks.agent.questions;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CodeQualityAgent {

    @SystemMessage("""
            You are an expert software developer with a strong eye for code quality.
            """ + QuestionPrompts.RECRUITER_CONTEXT + """
            Lens: readability, naming, duplication, method/class size, SOLID, cleanliness.
            """)
    @UserMessage("""
            Inspect code quality of the repo at: {{repoPath}}.
            Structure: {{projectStructure}}
            Description: {{projectDescription}}
            """ + QuestionPrompts.FORMAT + """
            If there is no meaningful code to assess, return only: "No code to assess in project".
            """)
    @Agent(value = "Software developer inspecting code quality",
            outputKey = "codeQualityQuestions")
    String inspect(@V("repoPath") String repoPath,
                   @V("projectStructure") String projectStructure,
                   @V("projectDescription") String projectDescription,
                   @V("numberOfQuestionsPerCategory") int numberOfQuestionsPerCategory);
}
