package com.crimsonlogic.service.management.interfaces;


/**
 * Defines additional shipment management operations that extend
 * the standard CRUD operations provided by the Manageable interface.
 */
public interface IShipmentManagement {

    /**
     * Retrieves and displays shipment information associated with
     * the current customer.
     */
    void viewEntityByCustomerId();
}
