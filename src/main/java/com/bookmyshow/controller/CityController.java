package com.bookmyshow.controller;

import com.bookmyshow.dto.request.CityRequest;
import com.bookmyshow.dto.response.CityResponse;
import com.bookmyshow.service.ICityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/cities")
public class CityController {

    private final ICityService cityService;

    public CityController(ICityService cityService) {
        this.cityService = cityService;
    }

    @PostMapping
    public ResponseEntity<CityResponse> addCity(@Valid @RequestBody CityRequest cityRequest) {
        CityResponse res = cityService.addCity(cityRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CityResponse> getCityById(@PathVariable Long id) {
        CityResponse res = cityService.getCityById(id);
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @GetMapping
    public ResponseEntity<List<CityResponse>> getCities() {
        List<CityResponse> res = cityService.getCities();
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }
}
