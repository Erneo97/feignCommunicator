package pl.erneo97.git_communicator.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.erneo97.git_communicator.RepositoryRepository;
import pl.erneo97.git_communicator.exception.ExceptionMessages;
import pl.erneo97.git_communicator.exception.RepositoryAlreadyExistsException;
import pl.erneo97.git_communicator.model.Repository;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RepositoryServiceTest {

    private final static LocalDateTime NOW = LocalDateTime.of(2026, 11, 27, 11, 6, 1);

    @Mock
    private RepositoryRepository repositoryRepository;

    @InjectMocks
    private RepositoryService repositoryService;


    @Test
    void addRepositoryLocal_RepositoryCreated_returnsNewRepository() {
        // given
        Repository repository = Repository.builder()
                .fullName("owner/repo")
                .createdAt(NOW.minusYears(1)).build();
        when(repositoryRepository.save(repository))
                .thenReturn(repository);

        // when
        Repository created = repositoryService.addRepositoryLocal(repository);

        // then
        assertEquals(created.getFullName(), repository.getFullName());
        assertEquals(created.getCreatedAt(), repository.getCreatedAt());
    }

    @Test
    void addRepositoryLocal_isExist_throwAlreadyExist() {
        // given
        Repository repository = Repository.builder()
                .fullName("owner/repo")
                .createdAt(NOW.minusYears(1)).build();
        when(repositoryRepository.existsByFullName(repository.getFullName()))
                .thenReturn(true);

        // when
        RepositoryAlreadyExistsException exception =
                assertThrows(RepositoryAlreadyExistsException.class, () -> repositoryService.addRepositoryLocal(repository));


        // then
        assertEquals(String.format(ExceptionMessages.REPOSITORY_ALREADY_EXISTS, repository.getFullName()), exception.getMessage());
        verify(repositoryRepository, never()).save(any());
    }

}