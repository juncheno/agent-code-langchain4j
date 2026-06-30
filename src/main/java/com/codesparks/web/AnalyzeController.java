package com.codesparks.web;

import com.codesparks.agent.MainAgent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analyze")
public class AnalyzeController {

    private final MainAgent mainAgent;

    public AnalyzeController(MainAgent mainAgent) {
        this.mainAgent = mainAgent;
    }

    private static final int DEFAULT_NUMBER_OF_QUESTIONS = 5;

    @PostMapping
    public String analyze(@RequestBody AnalyzeRequest request) {
        int numberOfQuestions = request.numberOfQuestions() != null
                ? request.numberOfQuestions()
                : DEFAULT_NUMBER_OF_QUESTIONS;

        return mainAgent.analyzeRepo(request.repositoryUrl(), numberOfQuestions, request.numberOfQuestionsPerCategory());
    }

    public record AnalyzeRequest(String repositoryUrl, Integer numberOfQuestions, Integer numberOfQuestionsPerCategory) {}

}