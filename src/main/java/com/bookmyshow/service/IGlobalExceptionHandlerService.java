package com.bookmyshow.service;

import com.bookmyshow.dto.response.ApiErrorResponse;
import org.springframework.http.HttpStatus;

public interface IGlobalExceptionHandlerService {

    ApiErrorResponse populateApiErrorResponse(Exception ex, HttpStatus httpStatus);
}
