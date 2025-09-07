package com.example.fleet_management_api.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
  private Long id;
    private String name;
    private double latitude;
    private double longitude;  
}
