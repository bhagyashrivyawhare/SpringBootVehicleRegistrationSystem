package com.vehicle.serviceimpl;

import com.vehicle.entity.Vehicles;
import com.vehicle.repository.VehicleRepository;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {
    @Autowired
    VehicleRepository vehicleRepository;

    @Override
    public Vehicles addNew(Vehicles vehicles) {
       Vehicles newVehicle= vehicleRepository.save(vehicles);
        return newVehicle;
    }
//search by model
    @Override
    public List<Vehicles> searchByModel(String model) {
        return vehicleRepository.searchByModel(model);
    }

    @Override
    public List<Vehicles> searchByYear(int year) {
        return vehicleRepository.searchByYear(year);
    }

    @Override
    public Vehicles updateVehicleNumber(int id, Vehicles vehicles) {
        Vehicles vehicles1=vehicleRepository.findById(id).orElseThrow(()->new IllegalArgumentException());
        vehicles1.setVehicleNumber(vehicles.getVehicleNumber());
      Vehicles updateNumber=  vehicleRepository.save(vehicles1);
        return updateNumber;
    }

    @Override
    public String deleById(int id) {
        vehicleRepository.deleteById(id);
        String msg="Vehicle delete with id " +id;
        return msg;
    }

//    @Override
//    public Vehicles updateVehicleNumber(int id, Vehicles vehicles) {
//        return null;
//    }

}
