package com.bookmyshow.controller;

import com.bookmyshow.dto.request.CinemaRequest;
import com.bookmyshow.dto.response.CinemaResponse;
import com.bookmyshow.service.ICinemaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/cinemas")
public class CinemaController {

    private final ICinemaService cinemaService;

    public CinemaController(ICinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @PostMapping
    public ResponseEntity<CinemaResponse> addCinema(@Valid @RequestBody CinemaRequest cinemaRequest) {
        CinemaResponse res = cinemaService.addCinema(cinemaRequest);
        int a = 5/0;
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CinemaResponse> getCinemaById(@PathVariable Long id) {
        CinemaResponse res = cinemaService.getCinemaById(id);
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @GetMapping
    public ResponseEntity<List<CinemaResponse>> getCinemas() {
        List<CinemaResponse> res = cinemaService.getCinemas();
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }
}
