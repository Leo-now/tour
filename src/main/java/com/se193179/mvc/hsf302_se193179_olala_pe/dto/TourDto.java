package com.se193179.mvc.hsf302_se193179_olala_pe.dto;

import com.se193179.mvc.hsf302_se193179_olala_pe.entity.Tour;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.Nationalized;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TourDto {

    private Integer id;

    @NotBlank(message = "the tourName is required")
    @Size(max = 50, message = "Model max length is 50")
    @Pattern(regexp = "^\\S(.*\\S)?$", message = "tourName must not have space at the start or end")
    private String tourName;

    @Size(max = 200)
    @NotNull
    @Nationalized
    @Column(name = "destination", nullable = false, length = 200)
    @NotBlank(message = "the destination is required")
    private String destination;

    @NotNull
    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @NotNull
    @Column(name = "duration", nullable = false)
    private Integer duration;

    @NotNull
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull(message = "the price is required")
    @DecimalMin(value = "0", inclusive = false, message = "Price must be greater than 0")
    @DecimalMax(value = "100000", inclusive = false, message = "Price must be less than 10000")
    @Column(name = "price", nullable = false)
    private Double price;

    @Size(max = 10)
    @NotNull
    @Nationalized
    @Column(name = "status", nullable = false, length = 10)
    private String status;

    public TourDto() {
    }

    public TourDto(Integer id, String tourName, String destination, Integer capacity, Integer duration, LocalDate startDate, Double price, String status) {
        this.id = id;
        this.tourName = tourName;
        this.destination = destination;
        this.capacity = capacity;
        this.duration = duration;
        this.startDate = startDate;
        this.price = price;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTourName() {
        return tourName;
    }

    public void setTourName(String tourName) {
        this.tourName = tourName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public TourDto convertFromEntityToDto(Tour tour){
        return new TourDto(tour.getId(),tour.getTourName(),tour.getDestination(),
                           tour.getCapacity(),tour.getDuration(),tour.getStartDate(),
                tour.getPrice(),tour.getStatus());
    }
}
