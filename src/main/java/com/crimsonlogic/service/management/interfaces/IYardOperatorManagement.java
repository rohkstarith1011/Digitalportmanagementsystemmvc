package com.crimsonlogic.service.management.interfaces;



import com.crimsonlogic.model.implementationclasses.user.YardOperator;

/**
 * Defines additional Yard Operator management operations that extend
 * the standard CRUD operations provided by the Manageable interface.
 *
 * <p>The interface provides operations for updating an authenticated
 * Yard Operator, reassigning a Yard Operator to a yard, and viewing
 * an authenticated Yard Operator's details.</p>
 */
public interface IYardOperatorManagement {

    /**
     * Updates the details of the specified logged-in Yard Operator.
     *
     * @param loggedInYardOperator authenticated Yard Operator whose
     *                             details are being updated
     */
	YardOperator updateEntity(
            YardOperator loggedInYardOperator);

    /**
     * Reassigns a Yard Operator to a different yard.
     */
	YardOperator reAssignYard(
            String yardOperatorId,
            String newYardId);

    /**
     * Displays the details of the specified logged-in Yard Operator.
     *
     * @param loggedInYardOperator authenticated Yard Operator whose
     *                             details are being displayed
     */
	 YardOperator viewEntityById(
	            YardOperator loggedInYardOperator);
}
