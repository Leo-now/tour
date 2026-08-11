package com.se193179.mvc.hsf302_se193179_olala_pe.service.impl;

import com.se193179.mvc.hsf302_se193179_olala_pe.dto.TourDto;
import com.se193179.mvc.hsf302_se193179_olala_pe.entity.Tour;
import com.se193179.mvc.hsf302_se193179_olala_pe.repository.TourRepo;
import com.se193179.mvc.hsf302_se193179_olala_pe.service.TourService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TourServiceImpl implements TourService {

    @Autowired
    private TourRepo repo;

    @Override
    public void CreateTour(TourDto tourDto) {
        Tour tour = new Tour();
        tour.setId(tourDto.getId());
        tour.setTourName(tourDto.getTourName());
        tour.setDestination(tourDto.getDestination());
        tour.setDuration(tourDto.getDuration());
        tour.setPrice(tourDto.getPrice());
        tour.setCapacity(tourDto.getCapacity());
        tour.setStartDate(tourDto.getStartDate());
        tour.setStatus(tourDto.getStatus());
        repo.save(tour);
    }


    @Override
    public List<TourDto> getAllTour() {
        return repo.findAll()
                .stream()
                .map(c -> new TourDto().convertFromEntityToDto(c))
                .toList();
    }

    @Override
    public List<TourDto> searchTour(String keyw) {
        return repo.findByTourNameContainingIgnoreCase(keyw)
                .stream()
                .map(c -> new TourDto().convertFromEntityToDto(c))
                .toList();
    }

    @Override
    public boolean isTourExists(String tour) {
        return false;
    }

    @Override
    public void deleteTour(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public TourDto getTourByIdView(Integer id) {
        Tour tour = repo.findById(id).orElse(null);
        if (tour == null) return null;
        return new TourDto().convertFromEntityToDto(tour);
    }





    @Override
    public void updateTour(TourDto tourDto) {
        Tour tour = repo.findById(tourDto.getId()).orElseThrow();
        tour.setId(tourDto.getId());        //copy trên xuống
        tour.setTourName(tourDto.getTourName());
        tour.setDestination(tourDto.getDestination());
        tour.setDuration(tourDto.getDuration());
        tour.setPrice(tourDto.getPrice());
        tour.setCapacity(tourDto.getCapacity());
        tour.setStartDate(tourDto.getStartDate());
        tour.setStatus(tourDto.getStatus());
        repo.save(tour);
    }

    @Override
    public boolean isTourExistsForUpdate(String tourName, Integer id) {
        return repo.existsByTourNameAndIdNot(tourName, id);    }


}
