package pl.erneo97.git_communicator.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class GithubProxyException extends RuntimeException {
    private final HttpStatus httpStatus;

    public GithubProxyException(HttpStatus status, String message) {
        super(message);
        this.httpStatus = status;
    }
}
