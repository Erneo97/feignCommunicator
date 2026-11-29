package pl.erneo97.git_communicator.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record RepositoryDto (
        String fullName,
        String description,
        String cloneUrl,
        long stars,
        LocalDateTime createdAt
) {
}
