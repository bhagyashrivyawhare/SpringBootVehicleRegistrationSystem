package com.vehicle.controller;

import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class vehicleController {
    @Autowired
    VehicleService vehicleService;
}
