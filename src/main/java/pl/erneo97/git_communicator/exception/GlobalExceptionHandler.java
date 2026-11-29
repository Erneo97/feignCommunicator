package pl.erneo97.git_communicator.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(RepositoryGlobalException.class)
    ProblemDetail handleGlobal(RepositoryGlobalException exception) {
        log.warn("Error domain, status: {}, msg: {}", exception.getHttpStatus(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                exception.getHttpStatus(),
                exception.getMessage()
        );
    }

    @ExceptionHandler(FeignException.class)
    ProblemDetail handleGithub(FeignException exception) {
        log.warn("Github API request failed; status: {}, msg: {}", exception.status(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                String.format("Github API request failed staus %d", exception.status())
        );
    }
}
