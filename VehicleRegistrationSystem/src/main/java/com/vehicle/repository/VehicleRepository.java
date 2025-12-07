package com.vehicle.repository;

import com.vehicle.entity.Vehicles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicles,Integer> {

    //search my model
    @Query("SELECT v FROM Vehicles v WHERE v.model = :model")
    List<Vehicles> searchByModel(@Param("model") String model);
    // Search by registration year (Native SQL)
    @Query(value = "SELECT * FROM vehicles WHERE registration_year = :year", nativeQuery = true)
    List<Vehicles> searchByYear(@Param("year") int year);

    // Update vehicle number using native query
   // @Modifying
    //@Transactional
    @Query(value = "UPDATE vehicles SET vehicle_number = :number WHERE id = :id", nativeQuery = true)
    int updateVehicleNumber(@Param("id") int id, @Param("number") String number);

}
