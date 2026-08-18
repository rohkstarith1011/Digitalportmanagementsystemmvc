package com.crimsonlogic.service.management.interfaces;



import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.implementationclasses.user.Customer;

/**
 * Defines additional cargo management operations that extend the
 * standard Manageable CRUD contract.
 *
 * <p>The interface exposes customer-specific cargo creation and
 * customs-cleared cargo retrieval operations.</p>
 */
public interface ICargoManagement {

    /**
     * Creates cargo for the specified customer.
     *
     * @param customer customer who owns the cargo
     * @return the created cargo
     */
    Cargo createEntity(Customer customer);

    /**
     * Retrieves cargo records that have completed customs clearance.
     */
    void viewCustomsClearedCargos();
}
