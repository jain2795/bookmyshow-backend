package com.bookmyshow.repository;

import com.bookmyshow.entity.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICinemaRepository extends JpaRepository<Cinema, Long> {
}
