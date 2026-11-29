package pl.erneo97.git_communicator.dto;

import java.time.LocalDate;

public record RepositoryCommand (
        String description,
        String cloneUrl,
        long stars,
        LocalDate createdAt
) {
}
