package pl.erneo97.git_communicator.exception;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ExceptionMessages {
    public static final String REPOSITORY_NOT_FOUND = "Repository '%s' not found";
    public static final String REPOSITORY_ALREADY_EXISTS = "Repository with name %s already exists";
}

