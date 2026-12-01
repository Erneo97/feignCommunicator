package pl.erneo97.git_communicator.retryer;

import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;

import java.util.Date;

public class Custom5xxErrorDecoder implements ErrorDecoder {
    private final ErrorDecoder defaultDecoder = new ErrorDecoder.Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        if (response.status() >= 500) {
            return new RetryableException(
                    response.status(),
                    "Server error " + response.status(),
                    response.request().httpMethod(),
                    null,
                    (Date) null,
                    response.request());
        }
        return defaultDecoder.decode(methodKey, response);
    }
}
