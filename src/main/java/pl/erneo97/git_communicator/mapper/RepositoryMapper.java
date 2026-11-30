package pl.erneo97.git_communicator.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pl.erneo97.git_communicator.dto.RepositoryCreateCommand;
import pl.erneo97.git_communicator.model.GithubRepository;
import pl.erneo97.git_communicator.model.Repository;
import pl.erneo97.git_communicator.dto.RepositoryDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RepositoryMapper {
    RepositoryDto toDto(GithubRepository githubRepository);

    RepositoryDto toDto(Repository repository);

    @Mapping(target = "fullName", expression = "java(fullName(owner, name))")
    @Mapping(target = "id", ignore = true)
    Repository toRepository(RepositoryCreateCommand command, String owner, String name);

    default String fullName(String owner, String name) {
        return String.format("%s/%s", owner, name);
    }
}
