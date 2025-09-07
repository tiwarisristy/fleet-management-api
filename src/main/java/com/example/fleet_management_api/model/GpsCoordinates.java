package com.example.fleet_management_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GpsCoordinates {
    private double latitude;
    private double longitude;
}