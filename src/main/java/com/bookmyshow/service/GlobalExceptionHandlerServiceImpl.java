package com.bookmyshow.service;

import com.bookmyshow.dto.response.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class GlobalExceptionHandlerServiceImpl implements IGlobalExceptionHandlerService {

    @Override
    public ApiErrorResponse populateApiErrorResponse(Exception ex, HttpStatus httpStatus) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setCode(httpStatus.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setTimestamp(LocalDateTime.now());
        return apiErrorResponse;
    }
}
