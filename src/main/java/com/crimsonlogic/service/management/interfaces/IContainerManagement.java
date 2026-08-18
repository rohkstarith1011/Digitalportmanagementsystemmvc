package com.crimsonlogic.service.management.interfaces;



import com.crimsonlogic.model.enums.CargoType;
import com.crimsonlogic.model.enums.ContainerType;

/**
 * Defines additional container management operations that extend
 * the standard Manageable CRUD contract.
 *
 * <p>The interface exposes container assignment, availability,
 * and compatibility operations.</p>
 */
public interface IContainerManagement {

    /**
     * Assigns cargo to a suitable container.
     */
    void assignCargo();

    /**
     * Removes cargo from its assigned container.
     */
    void removeCargo();

    /**
     * Assigns a container to a yard.
     */
    void assignYard();

    /**
     * Assigns a container to a vessel.
     */
    void assignVessel();

    /**
     * Displays containers that are currently available.
     */
    void viewAvailableContainers();

    /**
     * Determines whether the specified cargo type is compatible
     * with the specified container type.
     *
     * @param cargoType cargo type to validate
     * @param containerType container type to validate
     * @return true when the cargo and container types are compatible;
     *         otherwise false
     */
    boolean isContainerCompatible(
            CargoType cargoType,
            ContainerType containerType);
}