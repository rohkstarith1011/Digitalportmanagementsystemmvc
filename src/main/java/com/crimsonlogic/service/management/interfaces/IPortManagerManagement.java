package com.crimsonlogic.service.management.interfaces;



import com.crimsonlogic.model.implementationclasses.user.PortManager;

/**
 * Defines additional Port Manager management operations that extend
 * the standard CRUD operations provided by the Manageable interface.
 */
public interface IPortManagerManagement {

    /**
     * Updates the details of the currently authenticated Port Manager
     * or the Port Manager selected by an administrator.
     *
     * @param loggedInPortManager authenticated Port Manager whose details
     *                            are being updated; may be null when the
     *                            operation is initiated by an administrator
     */
	PortManager updateEntity(PortManager entity);

    /**
     * Reassigns a Port Manager to another port.
     */
	PortManager reAssignPort(
	        String portManagerId,
	        String newPortId);

    /**
     * Displays the details of the currently authenticated Port Manager
     * or a Port Manager selected by an administrator.
     *
     * @param loggedInPortManager authenticated Port Manager whose details
     *                            are being viewed; may be null when the
     *                            operation is initiated by an administrator
     */
    PortManager viewEntityById(
            PortManager loggedInPortManager );
   
}
