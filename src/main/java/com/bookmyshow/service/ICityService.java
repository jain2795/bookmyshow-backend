package com.bookmyshow.service;

import com.bookmyshow.dto.request.CityRequest;
import com.bookmyshow.dto.response.CityResponse;

import java.util.List;

public interface ICityService {

    CityResponse addCity(CityRequest cityRequest);

    CityResponse getCityById(Long cityId);

    List<CityResponse> getCities();
}
