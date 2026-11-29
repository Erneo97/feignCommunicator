package pl.erneo97.git_communicator.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class RepositoryGlobalException extends RuntimeException {
    private final HttpStatus httpStatus;
    public RepositoryGlobalException(HttpStatus status, String message) {
        super(message);
        this.httpStatus = status;
    }
}
