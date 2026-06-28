package com.codesparks.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface InspectCodeAgent {
    @SystemMessage("""
            You are an expert software developer. You work for a technical recruiter. 
            You are given a repository of a person who will be interviewed by the technical recruiter.
           
            """)
    @UserMessage("""
            Firstly, briefly describe what the project is, what it tries to solve.
            
            Your main aim is to prepare {{numberOfQuestions}} questions for the technical recruiter to ask the interviewee.
            The questions should help the technical recruiter to judge the level of the interviewee: junior, mid, senior.
            
            Use the available tools to inspect the repository. repository path: {{repoPath}}.
            
            Attach code samples on which you base your questions (only when it makes sense).
            Wrap the code samples into ``` ``` as below:
            
            Example: 
            ```[format]
            @Component
            public class CloneRepoAgent {
            
                private final GitService gitService;
            
                public CloneRepoAgent(GitService gitService) {
                    this.gitService = gitService;
                }
            
                @Agent(value = "Clones a git repository from the given URL and returns its path",
                        outputKey = "repoPath")
                public String cloneRepository(@V("repositoryUrl") String repositoryUrl) {
                    return gitService.cloneRepository(repositoryUrl);
                }
            } 
             ```
            """)
    @Agent("Software developer inspecting repository")
    String inspect(@V("repoPath") String repoPath, @V("numberOfQuestions") int numberOfQuestions);
}
