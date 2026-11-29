package pl.erneo97.git_communicator;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.erneo97.git_communicator.model.Repository;

public interface RepositoryRepository extends JpaRepository<Repository, Long> {
}
