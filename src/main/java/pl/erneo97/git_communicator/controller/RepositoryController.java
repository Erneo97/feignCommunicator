package pl.erneo97.git_communicator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.erneo97.git_communicator.dto.RepositoryUpdateCommand;
import pl.erneo97.git_communicator.facade.LocalRepositoryFacade;
import pl.erneo97.git_communicator.mapper.RepositoryMapper;
import pl.erneo97.git_communicator.dto.RepositoryDto;
import pl.erneo97.git_communicator.provider.GithubRepositoryProvider;

@RestController
@RequestMapping("/repositories")
@RequiredArgsConstructor
public class RepositoryController {
    private final RepositoryMapper repositoryMapper;
    private final GithubRepositoryProvider repositoryProvider;
    private final LocalRepositoryFacade localRepositoryFacade;

    @GetMapping("/{owner}/{repository-name}")
    public RepositoryDto getRepository(@PathVariable("owner") String owner, @PathVariable("repository-name") String repositoryName) {
        return repositoryMapper.toDto(repositoryProvider.getRepositoryGithub(owner, repositoryName));
    }

    @PostMapping("/{owner}/{repository-name}")
    @ResponseStatus(HttpStatus.CREATED)
    public RepositoryDto createRepository(@PathVariable("owner") String owner,
                                          @PathVariable("repository-name") String repositoryName) {
        return repositoryMapper.toDto(
                localRepositoryFacade.addRepositoryLocal(owner, repositoryName));
    }

    @PutMapping("/{owner}/{repository-name}")
    public RepositoryDto updateRepository(@Valid @RequestBody RepositoryUpdateCommand command,
                                          @PathVariable("owner") String owner,
                                          @PathVariable("repository-name") String repositoryName) {
        return repositoryMapper.toDto(
                localRepositoryFacade.updateRepositoryLocal(owner, repositoryName, command));
    }

    @DeleteMapping("/{owner}/{repository-name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRepository(
            @PathVariable("owner") String owner,
            @PathVariable("repository-name") String repositoryName) {

        localRepositoryFacade.deleteRepositoryLocal(owner, repositoryName);
    }
}
