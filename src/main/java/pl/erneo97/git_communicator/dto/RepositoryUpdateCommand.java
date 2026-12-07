package pl.erneo97.git_communicator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;

public record RepositoryUpdateCommand (
        @NotBlank(message = "field is required")
        String fullName,

        @NotBlank(message = "field is required")
        String description,

        @NotBlank(message = "field is required")
        String cloneUrl,

        @PositiveOrZero(message = "stars must be zero or a positive number")
        long stars,

        @Past(message = "createdAt must be in the past")
        LocalDateTime createdAt
){
}
