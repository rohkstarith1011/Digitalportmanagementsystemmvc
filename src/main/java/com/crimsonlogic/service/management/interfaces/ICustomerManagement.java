package com.crimsonlogic.service.management.interfaces;

import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.interfaces.Manageable;

/**
 * Defines additional customer-specific management operations
 * beyond the standard CRUD operations.
 */
public interface ICustomerManagement
        extends Manageable<Customer, String> {

    /**
     * Updates the details of the currently logged-in customer.
     *
     * @param loggedInCustomer customer whose details are to be updated
     * @return updated customer
     */
    Customer updateLoggedInCustomer(Customer loggedInCustomer);
}