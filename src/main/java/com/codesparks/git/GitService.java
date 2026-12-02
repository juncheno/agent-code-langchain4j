package com.codesparks.git;

import lombok.extern.slf4j.Slf4j;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;

import java.io.File;

@Slf4j
@Service
public class GitService {

    private static final String BASE_DIRECTORY = "cloned_repositories";
    private static final int MAX_CLONE_ATTEMPTS = 3;

    /**
     * Clones the given repository into {@code cloned_repositories}.
     *
     * @param repositoryUrl URL of the repository to clone
     * @return absolute path to the cloned repository
     */
    public String cloneRepository(String repositoryUrl) {
        File targetDirectory = new File(BASE_DIRECTORY);
        GitAPIException lastFailure = null;

        for (int attempt = 1; attempt <= MAX_CLONE_ATTEMPTS; attempt++) {
            try (Git git = Git.cloneRepository()
                    .setURI(repositoryUrl)
                    .setDirectory(targetDirectory)
                    .call()) {
                return targetDirectory.getAbsolutePath();
            } catch (GitAPIException e) {
                lastFailure = e;
                log.warn("Clone attempt {}/{} failed for {}: {}",
                        attempt, MAX_CLONE_ATTEMPTS, repositoryUrl, e.getMessage());
                cleanup();
                if (attempt < MAX_CLONE_ATTEMPTS) {
                    sleepBeforeRetry(attempt);
                }
            }
        }

        throw new IllegalStateException("Failed to clone repository: " + repositoryUrl, lastFailure);
    }

    private void sleepBeforeRetry(int attempt) {
        try {
            Thread.sleep(1000L * attempt);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Deletes everything from the {@code cloned_repositories} directory.
     * The directory itself is kept (empty).
     */
    public void cleanup() {
        File baseDirectory = new File(BASE_DIRECTORY);
        File[] contents = baseDirectory.listFiles();
        if (contents == null) {
            return;
        }

        for (File file : contents) {
            boolean deleted = FileSystemUtils.deleteRecursively(file);
            if (!deleted) {
                throw new IllegalStateException("Failed to delete: " + file.getPath());
            }
        }
    }
}
