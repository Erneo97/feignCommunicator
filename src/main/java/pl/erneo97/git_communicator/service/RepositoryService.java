package pl.erneo97.git_communicator.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.erneo97.git_communicator.RepositoryRepository;
import pl.erneo97.git_communicator.client.GithubClient;
import pl.erneo97.git_communicator.model.GithubRepository;
import pl.erneo97.git_communicator.model.Repository;

@Service
@Slf4j
@RequiredArgsConstructor
public class RepositoryService {
    private final GithubClient githubClient;
    private final RepositoryRepository repositoryRepository;

    public GithubRepository getRepositoryGithub(String owner, String repo) {
        GithubRepository githubRepository = githubClient.getRepositoryInformation(owner, repo);
        log.info("Downloaded repository full name: {}", githubRepository.fullName());
        return githubRepository;
    }

    public Repository addRepositoryLocal(Repository repository) {
        log.info("Add new repository to local db {}", repository.getFullName());
        return repositoryRepository.save(repository);
    }

}
