package com.bookmyshow.exception;

import com.bookmyshow.dto.response.ApiErrorResponse;
import com.bookmyshow.service.IGlobalExceptionHandlerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final IGlobalExceptionHandlerService globalExceptionHandlerService;

    public GlobalExceptionHandler(IGlobalExceptionHandlerService globalExceptionHandlerService){
        this.globalExceptionHandlerService = globalExceptionHandlerService;
    }

    // 404 - Resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ApiErrorResponse apiErrorResponse = globalExceptionHandlerService.populateApiErrorResponse(ex, HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiErrorResponse);
    }

    // 400 - Bean validation failures
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .toList();

        ApiErrorResponse apiErrorResponse = globalExceptionHandlerService.populateApiErrorResponse(ex, HttpStatus.BAD_REQUEST);
        apiErrorResponse.setError(errors);
        apiErrorResponse.setMessage("Validation failed");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiErrorResponse);
    }

    // 500 - Internal server error (For any unexpected exceptions)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFoundException(Exception ex) {
        log.error("Unexpected exception occurred", ex);
        ApiErrorResponse apiErrorResponse = globalExceptionHandlerService.populateApiErrorResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR);
        apiErrorResponse.setMessage("Something went wrong. Please try again later.");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiErrorResponse);
    }
}
