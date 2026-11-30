package pl.erneo97.git_communicator.exception;

import org.springframework.http.HttpStatus;

public class RepositoryAlreadyExistsException extends RepositoryGlobalException{
    public RepositoryAlreadyExistsException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
