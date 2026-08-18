package com.crimsonlogic.service.management.interfaces;


/**
 * Defines additional schedule management operations that extend
 * the standard CRUD operations provided by the Manageable interface.
 */
public interface IScheduleManagement {

    /**
     * Assigns a suitable vessel to an existing shipment schedule.
     */
    void assignVesselToSchedule();
}
