package com.bookmyshow.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class ApiErrorResponse {
    private int code;
    private String message;
    private List<String> error;
    private LocalDateTime timestamp;
}
