package com.codesparks.agent;

import com.codesparks.git.GitService;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;
import org.springframework.stereotype.Component;

@Component
public class CloneRepoAgent {

    private final GitService gitService;

    public CloneRepoAgent(GitService gitService) {
        this.gitService = gitService;
    }

    @Agent(value = "Clones a git repository from the given repositoryUrl and returns its absolute path",
            outputKey = "repoPath"
    )
    public String cloneRepository(@V("repositoryUrl") String repositoryUrl) {
        gitService.cleanup();
        return gitService.cloneRepository(repositoryUrl);
    }
}
