package pl.erneo97.git_communicator.exception;

import org.springframework.http.HttpStatus;

public class RepositoryNotFound extends RepositoryGlobalException {
    public RepositoryNotFound(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
