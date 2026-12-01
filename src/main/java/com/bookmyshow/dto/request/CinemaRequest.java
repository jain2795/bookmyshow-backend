package com.bookmyshow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class CinemaRequest {

    @NotNull(message = "City id is required")
    @Positive(message = "City id must be positive")
    private Long cityId;

    @NotBlank(message = "Cinema name is required")
    private String name;

    @NotBlank(message = "PIN code is required")
    private String pinCode;

    @NotBlank(message = "Address is required")
    private String address;
}
