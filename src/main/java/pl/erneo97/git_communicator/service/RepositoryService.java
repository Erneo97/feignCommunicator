package pl.erneo97.git_communicator.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.erneo97.git_communicator.RepositoryRepository;
import pl.erneo97.git_communicator.exception.ExceptionMessages;
import pl.erneo97.git_communicator.exception.RepositoryAlreadyExistsException;
import pl.erneo97.git_communicator.exception.RepositoryNotFound;

import pl.erneo97.git_communicator.model.Repository;

@Service
@Slf4j
@RequiredArgsConstructor
public class RepositoryService {
    private final RepositoryRepository repositoryRepository;

    @Transactional
    public Repository addRepositoryLocal(Repository repository) {
        if (repositoryRepository.existsByFullName(repository.getFullName())) {
            throw new RepositoryAlreadyExistsException(String.format(ExceptionMessages.REPOSITORY_ALREADY_EXISTS, repository.getFullName()));
        }
        log.info("Add new repository to local db {}", repository.getFullName());
        return repositoryRepository.save(repository);
    }

    @Transactional
    public void deleteRepositoryLocal(String fullName) {
        Repository localRepository = repositoryRepository.findByFullName(fullName)
                .orElseThrow(() -> new RepositoryNotFound(String.format(ExceptionMessages.REPOSITORY_NOT_FOUND, fullName)));

        log.info("Delete local repository {} id: {}", localRepository.getFullName(), localRepository.getId());
        repositoryRepository.deleteById(localRepository.getId());
    }

    @Transactional
    public Repository updateRepositoryLocal(String fullName, Repository repository) {
        Repository localRepository = repositoryRepository.findByFullName(fullName)
                .orElseThrow(() -> new RepositoryNotFound(String.format(ExceptionMessages.REPOSITORY_NOT_FOUND, repository.getFullName())));

        log.info("Update local repository {}", repository.getFullName());
        localRepository.update(repository.getFullName(), repository.getDescription(), repository.getCloneUrl(), repository.getStars(), repository.getCreatedAt());

        return repositoryRepository.save(localRepository);
    }

    @Transactional(readOnly = true)
    public Repository getLocalRepository(String owner, String repo) {
        log.info("Get local repository owner {} repository: {}", owner, repo);
        return repositoryRepository.findByFullName(Repository.createFullName(owner, repo))
                .orElseThrow(() -> new RepositoryNotFound(String.format(ExceptionMessages.REPOSITORY_NOT_FOUND,
                        Repository.createFullName(owner, repo))));
    }
}
