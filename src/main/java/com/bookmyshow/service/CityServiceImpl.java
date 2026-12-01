package com.bookmyshow.service;

import com.bookmyshow.dto.request.CityRequest;
import com.bookmyshow.dto.response.CityResponse;
import com.bookmyshow.entity.City;
import com.bookmyshow.exception.ResourceNotFoundException;
import com.bookmyshow.repository.ICityRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityServiceImpl implements ICityService {

    private final ICityRepository cityRepository;

    public CityServiceImpl(ICityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Override
    public CityResponse addCity(CityRequest cityRequest) {
        City city = createCity(cityRequest);
        City savedCity = cityRepository.save(city);
        return createCityResponse(savedCity);
    }

    @Override
    public CityResponse getCityById(Long cityId) {
        City savedCity = cityRepository.findById(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + cityId));
        return createCityResponse(savedCity);
    }

    @Override
    public List<CityResponse> getCities() {
        List<City> cities = cityRepository.findAll();
        List<CityResponse> cityResponseList = new ArrayList<>();
        for (City city : cities) {
            cityResponseList.add(createCityResponse(city));
        }
        return cityResponseList;
    }

    private CityResponse createCityResponse(City city) {
        CityResponse response = new CityResponse();
        response.setId(city.getId());
        response.setName(city.getName());
        return response;
    }

    private City createCity(CityRequest cityRequest) {
        City city = new City();
        city.setName(cityRequest.getName());
        return city;
    }
}
