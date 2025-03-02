package backend.academy.bot.controllers;

import backend.academy.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Arrays;
import java.util.List;

@RestControllerAdvice
public class GlobExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentNotValidException.class})
    public ApiErrorResponse handleBadRequest(Exception ex) {
        List<String> stacktrace = Arrays.stream(ex.getStackTrace()).map(StackTraceElement::toString).toList();
        return new ApiErrorResponse(
            "Некорректные параметры запроса",
            "400",
            ex.getClass().getName(),
            ex.getMessage(),
            stacktrace
        );
    }
}
