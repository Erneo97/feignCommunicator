package pl.erneo97.git_communicator.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record RepositoryCommand (
        String description,
        String cloneUrl,
        long stars,
        LocalDateTime createdAt
) {
}
