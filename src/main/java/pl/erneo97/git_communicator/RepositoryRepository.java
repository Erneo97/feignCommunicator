package pl.erneo97.git_communicator;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.erneo97.git_communicator.model.Repository;

import java.util.Optional;

public interface RepositoryRepository extends JpaRepository<Repository, Long> {
    Optional<Repository> findByFullName(String fullName);

    Boolean existsByFullName(String fullName);
}
