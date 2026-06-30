package com.codesparks.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

public interface MainAgent {
    @Agent
    String analyzeRepo(
            @V("repositoryUrl") String repositoryUrl,
            @V("numberOfQuestions") int numberOfQuestions,
            @V("numberOfQuestionsPerCategory") int numberOfQuestionsPerCategory
    );
}
