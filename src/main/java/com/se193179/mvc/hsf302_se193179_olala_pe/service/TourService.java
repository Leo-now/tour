package com.se193179.mvc.hsf302_se193179_olala_pe.service;

import com.se193179.mvc.hsf302_se193179_olala_pe.dto.TourDto;

import java.util.List;

public interface TourService {
    public void CreateTour(TourDto tourDto);
    public List<TourDto> getAllTour();
    List<TourDto> searchTour(String keyw);
    boolean isTourExists(String tour);
    void deleteTour(Integer id);
    TourDto getTourByIdView(Integer id);

    void updateTour(TourDto tourDto);
    boolean isTourExistsForUpdate(String tourName, Integer id);

}
