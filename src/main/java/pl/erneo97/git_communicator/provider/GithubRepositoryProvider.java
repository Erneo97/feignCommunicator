package pl.erneo97.git_communicator.provider;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.erneo97.git_communicator.client.GithubClient;
import pl.erneo97.git_communicator.exception.ExceptionMessages;
import pl.erneo97.git_communicator.exception.RepositoryNotFound;
import pl.erneo97.git_communicator.model.GithubRepository;
import pl.erneo97.git_communicator.model.Repository;

@Service
@Slf4j
@RequiredArgsConstructor
public class GithubRepositoryProvider {
    private final GithubClient githubClient;

    public GithubRepository getRepositoryGithub(String owner, String repo) {
        GithubRepository githubRepository = getRepositoryGithubOrThrow(owner, repo);
        log.info("Downloaded repository full name: {}", githubRepository.fullName());
        return githubRepository;
    }

    private GithubRepository getRepositoryGithubOrThrow(String owner, String repo) {
        try {
            return githubClient.getRepositoryInformation(owner, repo);
        } catch (FeignException.NotFound e) {
            throw new RepositoryNotFound(String.format(ExceptionMessages.REPOSITORY_NOT_FOUND, Repository.createFullName(owner, repo)));
        }
    }
}
