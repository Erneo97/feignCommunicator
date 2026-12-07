package pl.erneo97.git_communicator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.erneo97.git_communicator.dto.RepositoryUpdateCommand;
import pl.erneo97.git_communicator.model.GithubRepository;
import pl.erneo97.git_communicator.model.Repository;
import pl.erneo97.git_communicator.dto.RepositoryDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RepositoryMapper {
    RepositoryDto toDto(GithubRepository githubRepository);

    RepositoryDto toDto(Repository repository);

    @Mapping(target = "id", ignore = true)
    Repository toRepository(GithubRepository githubRepository);

    @Mapping(target = "id", ignore = true)
    Repository toRepository(RepositoryUpdateCommand command);

}
