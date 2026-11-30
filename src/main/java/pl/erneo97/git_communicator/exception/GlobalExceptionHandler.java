package pl.erneo97.git_communicator.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(RepositoryGlobalException.class)
    public ProblemDetail handleGlobal(RepositoryGlobalException exception) {
        log.warn("Error domain, status: {}, msg: {}", exception.getHttpStatus(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                exception.getHttpStatus(),
                exception.getMessage()
        );
    }

    @ExceptionHandler(FeignException.class)
    public ProblemDetail handleGithub(FeignException exception) {
        log.warn("Github API request failed; status: {}, msg: {}", exception.status(), exception.getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                String.format("Github API request failed staus %d", exception.status())
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleUnreadable(HttpMessageNotReadableException exception) {
        log.warn("request body is not valid JSON {}", exception.getMostSpecificCause().getMessage());
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "request body is not valid JSON");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
        List<Map<String, String>> errors = getListOfFieldErrorsFromException(exception);
        log.warn("rejected request {} break rules", errors.size());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,  "request body failed validation");
        problemDetail.setProperty("errors", errors);
        return problemDetail;
    }

    private List<Map<String, String>> getListOfFieldErrorsFromException(MethodArgumentNotValidException exception) {
        return exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .sorted(Comparator.comparing(FieldError::getField))
                .map(this::getFieldErrorInReturnFormat)
                .toList();
    }

    private Map<String, String> getFieldErrorInReturnFormat(FieldError fieldError) {
        Map<String, String> error = new HashMap<>();
        error.put("field", fieldError.getField());
        error.put("message", fieldError.getDefaultMessage());
        return error;
    }
}
