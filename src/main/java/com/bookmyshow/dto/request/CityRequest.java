package com.bookmyshow.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class CityRequest {

    @NotBlank(message = "City name is required")
    private String name;
}