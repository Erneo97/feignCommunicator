package pl.erneo97.git_communicator.dto;

import java.time.LocalDate;

public record RepositoryDto (
        String fullName,
        String description,
        String cloneUrl,
        long stars,
        LocalDate createdAt
) {
}
