package com.vehicle.service;

import com.vehicle.entity.Vehicles;

import java.util.List;

public interface VehicleService {
//    Add new vehicle
    Vehicles addNew(Vehicles vehicles);
//    Search by model
public List<Vehicles> searchByModel(String model);
//search by year
    public List<Vehicles> searchByYear(int year);
//    Update vehicle number
Vehicles updateVehicleNumber(int id, Vehicles vehicles);
//    Delete by ID
    String deleById(int id);
}
