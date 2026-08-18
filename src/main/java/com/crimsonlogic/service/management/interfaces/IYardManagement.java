package com.crimsonlogic.service.management.interfaces;



/**
 * Defines additional yard management operations that extend
 * the standard CRUD operations provided by the Manageable interface.
 *
 * <p>The interface provides operations for managing the assignment
 * and removal of containers associated with a yard.</p>
 */
public interface IYardManagement {

    /**
     * Assigns a container to the specified yard within a port.
     *
     * @param containerId identifier of the container to be assigned
     * @param portId identifier of the port associated with the yard
     */
    void assignContainerToYard(
            String containerId,
            String portId
    );

    /**
     * Removes a container from its currently assigned yard.
     *
     * @param containerId identifier of the container to be removed
     *                     from the yard
     */
    void removeContainerFromYard(
            String containerId
    );
}
