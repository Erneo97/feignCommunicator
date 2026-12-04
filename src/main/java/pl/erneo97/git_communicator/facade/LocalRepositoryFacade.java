package pl.erneo97.git_communicator.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.erneo97.git_communicator.mapper.RepositoryMapper;
import pl.erneo97.git_communicator.model.GithubRepository;
import pl.erneo97.git_communicator.model.Repository;
import pl.erneo97.git_communicator.provider.GithubRepositoryProvider;
import pl.erneo97.git_communicator.service.RepositoryService;

@Service
@RequiredArgsConstructor
public class LocalRepositoryFacade {
    private final RepositoryService repositoryService;
    private final GithubRepositoryProvider repositoryProvider;
    private final RepositoryMapper repositoryMapper;

    @Transactional
    public Repository addRepositoryLocal(String owner, String repositoryName) {
        GithubRepository repository = repositoryProvider.getRepositoryGithub(owner, repositoryName);
        return repositoryService.addRepositoryLocal(
                repositoryMapper.toRepository(repository));
    }
}
