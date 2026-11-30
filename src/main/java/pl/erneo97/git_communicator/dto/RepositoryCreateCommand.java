package pl.erneo97.git_communicator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDateTime;

public record RepositoryCreateCommand(
        @NotBlank(message = "Description must not be blank")
        String description,

        @NotBlank(message = "Clone URL is required")
        @URL(message = "Clone URL must be a valid URL")
        String cloneUrl,

        @PositiveOrZero(message = "Stars cannot be negative")
        long stars,

        @NotNull(message = "Creation date is required")
        @PastOrPresent(message = "Creation date cannot be in the future")
        LocalDateTime createdAt
) {
}
