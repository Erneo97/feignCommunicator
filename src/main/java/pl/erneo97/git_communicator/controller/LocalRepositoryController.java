package pl.erneo97.git_communicator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.erneo97.git_communicator.dto.RepositoryDto;
import pl.erneo97.git_communicator.mapper.RepositoryMapper;
import pl.erneo97.git_communicator.service.RepositoryService;

@RequestMapping("/local")
@RestController
@RequiredArgsConstructor
public class LocalRepositoryController {
    private final RepositoryService repositoryService;
    private final RepositoryMapper repositoryMapper;

    @GetMapping("/repositories/{owner}/{repository-name}")
    public RepositoryDto getRepository(@PathVariable("owner") String owner,
                                       @PathVariable("repository-name") String name) {
        return repositoryMapper.toDto(repositoryService.getLocalRepository(owner, name));
    }
}
