package com.bookmyshow.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phoneNo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
