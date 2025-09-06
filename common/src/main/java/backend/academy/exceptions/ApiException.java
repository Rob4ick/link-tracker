package backend.academy.exceptions;

import backend.academy.dto.ApiErrorResponse;
import lombok.Getter;

@Getter
public class ApiException extends RuntimeException {
    private final ApiErrorResponse apiErrorResponse;

    public ApiException(ApiErrorResponse apiErrorResponse) {
        super(apiErrorResponse.exceptionMessage());
        this.apiErrorResponse = apiErrorResponse;
    }
}
