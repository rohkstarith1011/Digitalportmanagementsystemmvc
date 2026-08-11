package com.crimsonlogic.dao;
import org.apache.ibatis.annotations.Param;


import com.crimsonlogic.model.compositionclasses.logistics.Cargo;

import java.util.List;

public interface CargoDAO {

    int addCargo(Cargo cargo);

    int updateCargo(Cargo cargo);

    int cancelCargo(String cargoId);
    
    int assignShipmentToCargo(Cargo cargo);
    
    int assignContainerToCargo(Cargo cargo);
    

    Cargo getCargoByIdAndCustomer(
            @Param("cargoId") String cargoId,
            @Param("customerId") String customerId
    );

    Cargo getCargoById(String cargoId);

    List<Cargo> getCargoByCustomer(String customerId);

    List<Cargo> getAllCargo();
    
    List<Cargo> getCargoByShipment(
            String shipmentId
    );

}