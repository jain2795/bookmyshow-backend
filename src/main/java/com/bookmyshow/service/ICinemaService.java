package com.bookmyshow.service;

import com.bookmyshow.dto.request.CinemaRequest;
import com.bookmyshow.dto.response.CinemaResponse;

import java.util.List;

public interface ICinemaService {

    CinemaResponse addCinema(CinemaRequest cinemaRequest);

    CinemaResponse getCinemaById(Long cinemaId);

    List<CinemaResponse> getCinemas();
}
