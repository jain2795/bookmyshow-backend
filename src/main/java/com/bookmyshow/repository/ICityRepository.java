package com.bookmyshow.repository;

import com.bookmyshow.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICityRepository extends JpaRepository<City, Long> {
}
