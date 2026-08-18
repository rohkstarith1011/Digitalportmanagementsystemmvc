package com.crimsonlogic.service.management.interfaces;



import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;

/**
 * Defines additional Customs Officer management operations
 * beyond the standard CRUD operations.
 */
public interface ICustomsOfficerManagement {

    /**
     * Reassigns an inspection zone to a Customs Officer.
     */
    void reAssignInspectionZone();

    /**
     * Updates the profile of the specified logged-in Customs Officer.
     *
     * @param loggedInCustomsOfficer authenticated Customs Officer
     * whose profile is updated
     */
    void updateEntity(CustomsOfficer loggedInCustomsOfficer);

    /**
     * Displays the profile of the specified logged-in Customs Officer.
     *
     * @param loggedInCustomsOfficer authenticated Customs Officer
     * whose profile is displayed
     */
    void viewEntityById(CustomsOfficer loggedInCustomsOfficer);
}