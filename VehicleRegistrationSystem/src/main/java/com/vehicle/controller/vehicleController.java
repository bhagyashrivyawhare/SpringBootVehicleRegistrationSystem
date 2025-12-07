package com.vehicle.controller;

import com.vehicle.entity.Vehicles;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class vehicleController {
    @Autowired
    VehicleService vehicleService;

    //Add new Vehicle
    @PostMapping("/saveVehicle")
    public ResponseEntity<Vehicles> saveVehicle(@RequestBody Vehicles vehicles){
      Vehicles newAdd=  vehicleService.addNew(vehicles);
      return new ResponseEntity<>(newAdd, HttpStatus.CREATED);
    }
    // Search vehicle by model
    @GetMapping("/search/model/{model}")
    public List<Vehicles> searchByModel(@PathVariable String model) {
        return vehicleService.searchByModel(model);
    }
    // Search by year
    @GetMapping("/search/year/{year}")
    public List<Vehicles> searchByYear(@PathVariable int year) {
        return vehicleService.searchByYear(year);
    }
    //update vehicle number
    @PutMapping("/update/{id}")
    public ResponseEntity<Vehicles> updateById(@PathVariable("id") int id,@RequestBody Vehicles vehicles){
       Vehicles updatedVehicle= vehicleService.updateVehicleNumber(id, vehicles);
       return new ResponseEntity<>(HttpStatus.OK);
    }
    //Delete by id
    @DeleteMapping("/delete-by-id/{id}")
    public ResponseEntity<String > deleteVehicle(@PathVariable("id") int id){
      String msg=  vehicleService.deleById(id);
      return new ResponseEntity<>(msg,HttpStatus.OK);
    }

}
