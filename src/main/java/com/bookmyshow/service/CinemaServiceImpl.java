package com.bookmyshow.service;

import com.bookmyshow.dto.request.CinemaRequest;
import com.bookmyshow.dto.response.CinemaResponse;
import com.bookmyshow.entity.Cinema;
import com.bookmyshow.entity.City;
import com.bookmyshow.exception.ResourceNotFoundException;
import com.bookmyshow.repository.ICinemaRepository;
import com.bookmyshow.repository.ICityRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CinemaServiceImpl implements ICinemaService {

    private final ICinemaRepository cinemaRepository;
    private final ICityRepository cityRepository;

    public CinemaServiceImpl(ICinemaRepository cinemaRepository, ICityRepository cityRepository) {
        this.cinemaRepository = cinemaRepository;
        this.cityRepository = cityRepository;
    }

    @Override
    public CinemaResponse addCinema(CinemaRequest cinemaRequest) {
        Cinema cinema = createCinema(cinemaRequest);
        Cinema savedCinema = cinemaRepository.save(cinema);
        return createCinemaResponse(savedCinema);
    }

    @Override
    public CinemaResponse getCinemaById(Long cinemaId) {
        Cinema savedCinema = cinemaRepository.findById(cinemaId)
                .orElseThrow(() -> new ResourceNotFoundException("Cinema not found with id: " + cinemaId));
        return createCinemaResponse(savedCinema);
    }

    @Override
    public List<CinemaResponse> getCinemas() {
        List<Cinema> cinemas = cinemaRepository.findAll();
        List<CinemaResponse> cinemaResponseList = new ArrayList<>();
        for (Cinema cinema : cinemas) {
            cinemaResponseList.add(createCinemaResponse(cinema));
        }
        return cinemaResponseList;
    }

    private CinemaResponse createCinemaResponse(Cinema cinema) {
        CinemaResponse response = new CinemaResponse();
        response.setId(cinema.getId());
        response.setName(cinema.getName());
        response.setAddress(cinema.getAddress());
        response.setPinCode(cinema.getPinCode());
        response.setCityId(cinema.getCity().getId());

        response.setCreatedAt(cinema.getCreatedAt());
        response.setUpdatedAt(cinema.getUpdatedAt());

        return response;
    }

    private Cinema createCinema(CinemaRequest cinemaRequest) {
        City city = cityRepository.findById(cinemaRequest.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found with id: " + cinemaRequest.getCityId()));

        Cinema cinema = new Cinema();
        cinema.setCity(city);
        cinema.setName(cinemaRequest.getName());
        cinema.setPinCode(cinemaRequest.getPinCode());
        cinema.setAddress(cinemaRequest.getAddress());
        return cinema;
    }
}
