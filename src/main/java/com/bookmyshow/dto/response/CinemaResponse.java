package com.bookmyshow.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class CinemaResponse {
    private Long id;
    private Long cityId;
    private String name;
    private String pinCode;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
