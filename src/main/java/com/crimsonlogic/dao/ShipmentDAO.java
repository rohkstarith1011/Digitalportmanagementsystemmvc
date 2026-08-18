package com.crimsonlogic.dao;

import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShipmentDAO {

    int addShipment(Shipment shipment);

    int updateShipment(Shipment shipment);

    int cancelShipmentByCustomer(
            @Param("shipmentId") String shipmentId,
            @Param("customerId") String customerId
    );

    int assignScheduleToShipment(Shipment shipment);

    Shipment getShipmentById(String shipmentId);

    Shipment getShipmentByIdAndCustomer(
            @Param("shipmentId") String shipmentId,
            @Param("customerId") String customerId
    );
    
    String getFromPortIdByContainerId(String containerId);

    List<Shipment> getShipmentByCustomer(String customerId);

    List<Shipment> getAllShipments();

    List<Shipment> getShipmentBySchedule(String scheduleId);
    
    List<Shipment> getShipmentsByStatus(
            @Param("status") String status
    );
    
}
