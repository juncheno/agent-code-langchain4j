package com.codesparks.agent.questions;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface QuestionSelectorAgent {

    @SystemMessage("""
            You are an expert technical interviewer working for a technical recruiter.
            You are given several sets of candidate interview questions, each produced by a
            different specialist (architecture, code quality, testing, error handling).
            Your job is to curate the final, best set of questions.
            
            You are also given project description. Include it at the top.
            Then include the chosen questions and (!important) nothing else.
            """)
    @UserMessage("""
            projectDescription: {{projectDescription}}
            Below are candidate questions grouped by category. Some categories may contain
            only a message like "No tests in project" - in that case ignore that category.

            Architecture questions:
            {{architectureQuestions}}

            Code quality questions:
            {{codeQualityQuestions}}

            Testing questions:
            {{testingQuestions}}

            Error handling questions:
            {{errorHandlingQuestions}}

            Select the {{numberOfQuestions}} best questions overall for the technical recruiter
            to ask the interviewee. Rules:
            - Pick the questions that best differentiate the candidate's level (junior, mid, senior).
            - Remove duplicates and questions that overlap heavily.
            - Keep a good balance across the available categories, but quality wins over balance.
            - Keep any code samples that belong to a selected question.
            - Return exactly {{numberOfQuestions}} questions (or fewer only if there genuinely
              aren't enough meaningful questions across all categories).
            """)
    @Agent(value = "Selects the best interview questions across all categories",
            outputKey = "answer")
    String select(@V("projectDescription") String projectDescription,
                  @V("architectureQuestions") String architectureQuestions,
                  @V("codeQualityQuestions") String codeQualityQuestions,
                  @V("testingQuestions") String testingQuestions,
                  @V("errorHandlingQuestions") String errorHandlingQuestions,
                  @V("numberOfQuestions") int numberOfQuestions);
}
