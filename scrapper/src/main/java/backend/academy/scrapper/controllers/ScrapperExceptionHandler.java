package backend.academy.scrapper.controllers;

import backend.academy.dto.ApiErrorResponse;
import backend.academy.exceptions.InvalidLinkException;
import backend.academy.exceptions.LinkNotFoundException;
import backend.academy.exceptions.UserAlreadyExistException;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ScrapperExceptionHandler {

    @ExceptionHandler(LinkNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleLinkNotFoundException(LinkNotFoundException e) {
        log.info("{} {} {}", e.userId(), e.url(), e.getMessage());
        return buildErrorResponse(e, e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidLinkException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidLinkException(InvalidLinkException e) {
        log.info(e.getMessage());
        return buildErrorResponse(e, e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse> handleUserAlreadyExistException(UserAlreadyExistException e) {
        log.info("id: {} - {}", e.id(), e.getMessage());
        return buildErrorResponse(e, e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ApiErrorResponse> handleMissingRequestHeader(MissingRequestHeaderException e) {
        return buildErrorResponse(
                e, "Отсутствует обязательный заголовок: " + e.getHeaderName(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleBadRequest(IllegalArgumentException e) {
        log.info(e.getMessage());
        return buildErrorResponse(e, "Неправильные параметры", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(NullPointerException e) {
        log.info(e.getMessage());
        return buildErrorResponse(e, e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleException(Exception e) {
        log.info(e.getClass() + ": " + e.getMessage());
        return buildErrorResponse(e, "Неизвестная ошибка", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ResponseEntity<ApiErrorResponse> buildErrorResponse(
            Exception e, String description, HttpStatus httpStatus) {
        ApiErrorResponse errorResponse = new ApiErrorResponse(
                description,
                String.valueOf(httpStatus.value()),
                e.getClass().getSimpleName(),
                e.getMessage(),
                Arrays.stream(e.getStackTrace())
                        .map(StackTraceElement::toString)
                        .toList());
        return ResponseEntity.status(httpStatus).body(errorResponse);
    }
}
