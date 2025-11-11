package org.example.softwareengineeringlab7.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CarDTO {
    private Long id;
    private String carBrand;
    private String carModel;
    private int carYear;
    private double carVolume;
    private double price;
}