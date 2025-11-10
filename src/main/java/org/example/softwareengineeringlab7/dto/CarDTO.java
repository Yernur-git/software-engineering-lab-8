package org.example.softwareengineeringlab7.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CarDTO {
    private Long id;
    private String carBrand;
    private String carModel;
    private int carYear;
    private double carVolume;
    private double price;
}