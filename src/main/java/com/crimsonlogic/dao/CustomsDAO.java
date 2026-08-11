package com.crimsonlogic.dao;

import java.util.List;

import com.crimsonlogic.model.compositionclasses.administration.CustomsClearance;

public interface CustomsDAO {

    int addClearance(CustomsClearance customsClearance);

    int updateClearance(CustomsClearance customsClearance);

    CustomsClearance getClearanceById(String clearanceId);

    CustomsClearance getClearanceByShipment(String shipmentId);

    List<CustomsClearance> getAllClearances();

}
