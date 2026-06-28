package com.codesparks.git;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;

import java.io.File;

@Service
public class GitService {

    private static final String BASE_DIRECTORY = "cloned_repositories";

    /**
     * Clones the given repository into {@code cloned_repositories}.
     *
     * @param repositoryUrl URL of the repository to clone
     * @return absolute path to the cloned repository
     */
    public String cloneRepository(String repositoryUrl) {
        File targetDirectory = new File(BASE_DIRECTORY);

        try (Git git = Git.cloneRepository()
                .setURI(repositoryUrl)
                .setDirectory(targetDirectory)
                .call()) {
            return targetDirectory.getAbsolutePath();
        } catch (GitAPIException e) {
            throw new IllegalStateException("Failed to clone repository: " + repositoryUrl, e);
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
