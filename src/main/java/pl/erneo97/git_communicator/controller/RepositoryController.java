package pl.erneo97.git_communicator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pl.erneo97.git_communicator.dto.RepositoryCreateCommand;
import pl.erneo97.git_communicator.mapper.RepositoryMapper;
import pl.erneo97.git_communicator.dto.RepositoryDto;
import pl.erneo97.git_communicator.model.Repository;
import pl.erneo97.git_communicator.provider.GithubRepositoryProvider;
import pl.erneo97.git_communicator.service.RepositoryService;

@RestController
@RequestMapping("/repositories")
@RequiredArgsConstructor
public class RepositoryController {
    private final RepositoryService repositoryService;
    private final RepositoryMapper repositoryMapper;
    private final GithubRepositoryProvider repositoryProvider;

    @GetMapping("/{owner}/{repository-name}")
    public RepositoryDto getRepository(@PathVariable("owner") String owner, @PathVariable("repository-name") String repositoryName) {
        return repositoryMapper.toDto(repositoryProvider.getRepositoryGithub(owner, repositoryName));
    }

    @PostMapping("/{owner}/{repository-name}")
    public RepositoryDto createRepository(@PathVariable("owner") String owner,
                                          @PathVariable("repository-name") String repositoryName,
                                          @Valid @RequestBody RepositoryCreateCommand command) {
        Repository newRepository = repositoryMapper.toRepository(command, owner, repositoryName);
        return repositoryMapper.toDto(
                repositoryService.addRepositoryLocal(newRepository));
    }
}
