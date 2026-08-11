package com.se193179.mvc.hsf302_se193179_olala_pe.repository;

import com.se193179.mvc.hsf302_se193179_olala_pe.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourRepo extends JpaRepository<Tour, Integer> {
    List<Tour> findByTourNameContainingIgnoreCase(String keyw);


    boolean existsByTourNameAndIdNot(String tourName, Integer id);



}