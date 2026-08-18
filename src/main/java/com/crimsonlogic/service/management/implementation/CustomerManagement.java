package com.crimsonlogic.service.management.implementation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.crimsonlogic.dao.CustomerDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.management.interfaces.ICustomerManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.PasswordUtil;
import com.crimsonlogic.utility.ValidationClass;


public class CustomerManagement implements ICustomerManagement {

	private final CustomerDAO customerDAO;
	

    /**
     * Creates a CustomerManagement service with the required
     * customer DAO dependency.
     *
     * @param customerDAO DAO used to perform customer persistence operations
     */
    public CustomerManagement(CustomerDAO customerDAO) {

        this.customerDAO = customerDAO;
    }
    
    /**
     * Creates a new customer after validating the supplied details.
     *
     * <p>If a customer with the same email already exists and is inactive,
     * the existing customer is reactivated instead of creating a duplicate
     * record. An active duplicate customer is rejected.</p>
     *
     * @param customer customer details to be registered
     * @return created or reactivated customer
     */
    @Override
    public Customer createEntity(Customer customer) {

        if (customer == null) {

            throw new InvalidDataException(
                    "Customer details cannot be empty.");
        }

        /*
         * Validate customer details before performing
         * any database operation.
         */
        if (!ValidationClass.validateCustomerName(
                customer.getUserName())) {

            throw new InvalidDataException(
                    "Customer name must contain only alphabets and single spaces "
                    + "and must be between 3 and 50 characters.");
        }

        if (!ValidationClass.validateEmail(
                customer.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address, "
                    + "for example: user@gmail.com.");
        }

        if (!ValidationClass.validatePhoneNumber(
                customer.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }

        if (!ValidationClass.validatePassword(
                customer.getPassword())) {

            throw new InvalidDataException(
                    "Password must be 8-20 characters long and contain "
                    + "at least one uppercase letter, one lowercase letter, "
                    + "one digit, and one special character (@#$%^&+=!).");
        }

        if (!ValidationClass.validateGSTNumber(
                customer.getGstNumber())) {

            throw new InvalidDataException(
                    "GST number must follow the valid 15-character "
                    + "GST format (for example: 22AAAAA0000A1Z5).");
        }

        if (!ValidationClass.validateCompanyName(
                customer.getCompanyName())) {

            throw new InvalidDataException(
                    "Company name must contain only alphabets and single spaces "
                    + "and must be between 3 and 50 characters.");
        }

        /*
         * Check whether a customer with the supplied
         * email already exists.
         */
        Customer existingCustomer =
                customerDAO.getCustomerByEmail(
                        customer.getUserEmail());

        if (existingCustomer != null) {

            /*
             * Retrieve the status directly from the database
             * because Customer does not contain customerStatus.
             */
            String customerStatus =
                    customerDAO.getCustomerStatusByEmail(
                            customer.getUserEmail());

            /*
             * Reactivate the existing customer instead of
             * creating a duplicate record.
             */
            if ("INACTIVE".equalsIgnoreCase(customerStatus)) {

                customer.setUserId(
                        existingCustomer.getUserId());

                customer.setPassword(
                        PasswordUtil.hashPassword(
                                customer.getPassword()));

                int rowsAffected =
                        customerDAO.reactivateCustomer(customer);

                if (rowsAffected > 0) {

                    return customer;
                }

                throw new OperationFailedException(
                        "Unable to reactivate the customer. "
                        + "Please try again later.");
            }

            /*
             * An active customer with the same email
             * already exists.
             */
            throw new OperationFailedException(
                    "Customer with this email already exists.");
        }

        /*
         * No existing customer was found, so create
         * a new customer.
         */
        customer.setUserId(
                IdGenerator.generateCustomerId());

        customer.setPassword(
                PasswordUtil.hashPassword(
                        customer.getPassword()));

        int rowsAffected =
                customerDAO.addCustomer(customer);

        if (rowsAffected > 0) {

            return customer;
        }

        throw new OperationFailedException(
                "Unable to register the customer. "
                + "Please try again later.");
    }
    
    
    /**
     * Updates an existing customer after validating the supplied details.
     *
     * @param customer customer details to be updated
     * @return updated customer
     */
    @Override
    public Customer updateEntity(Customer customer) {

        if (customer == null) {

            throw new InvalidDataException(
                    "Customer details cannot be empty.");
        }

        /*
         * Validate customer details before performing
         * the database update.
         */
        if (!ValidationClass.validateCustomerName(
                customer.getUserName())) {

            throw new InvalidDataException(
                    "Customer name must contain only alphabets and single spaces "
                    + "and must be between 3 and 50 characters.");
        }

        if (!ValidationClass.validateEmail(
                customer.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address, "
                    + "for example: user@gmail.com.");
        }

        if (!ValidationClass.validatePhoneNumber(
                customer.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }

        if (!ValidationClass.validatePassword(
                customer.getPassword())) {

            throw new InvalidDataException(
                    "Password must be 8-20 characters long and contain "
                    + "at least one uppercase letter, one lowercase letter, "
                    + "one digit, and one special character (@#$%^&+=!).");
        }

        if (!ValidationClass.validateGSTNumber(
                customer.getGstNumber())) {

            throw new InvalidDataException(
                    "GST number must follow the valid 15-character "
                    + "GST format (for example: 22AAAAA0000A1Z5).");
        }

        if (!ValidationClass.validateCompanyName(
                customer.getCompanyName())) {

            throw new InvalidDataException(
                    "Company name must contain only alphabets and single spaces "
                    + "and must be between 3 and 50 characters.");
        }

        /*
         * Verify that the customer exists and is active.
         */
        Customer existingCustomer =
                customerDAO.getCustomerById(
                        customer.getUserId());

        if (existingCustomer == null) {

            throw new UserNotFoundException(
                    "Customer not found.");
        }

        /*
         * Hash the password before storing it in the database.
         */
        customer.setPassword(
                PasswordUtil.hashPassword(
                        customer.getPassword()));

        int rowsAffected =
                customerDAO.updateCustomer(customer);

        if (rowsAffected > 0) {

            return customer;
        }

        throw new OperationFailedException(
                "Unable to update the customer. "
                + "Please try again later.");
    }
    
    /**
     * Deletes a customer using its identifier.
     *
     * @param customerId identifier of the customer to delete
     * @return true if the customer is successfully deleted;
     *         otherwise false
     */
    @Override
    public boolean deleteEntity(String customerId) {

        return customerDAO.deleteCustomer(customerId) > 0;
    }
    
    /**
     * Retrieves a customer using its identifier.
     *
     * @param customerId identifier of the customer to retrieve
     * @return customer associated with the specified identifier,
     *         or null if not found
     */
    @Override
    public Customer viewEntityById(String customerId) {

        return customerDAO.getCustomerById(customerId);
    }
    
    /**
     * Retrieves all customers registered in the system.
     *
     * @return list containing all registered customers
     */
    @Override
    public List<Customer> viewAllEntities() {

        return customerDAO.getAllCustomers();
    }
    
    /**
     * Updates the details of the currently logged-in customer.
     *
     * @param loggedInCustomer customer whose details are to be updated
     * @return updated customer when successful; otherwise null
     */
    @Override
    public Customer updateLoggedInCustomer(
            Customer loggedInCustomer) {

        int rowsAffected =
                customerDAO.updateCustomer(loggedInCustomer);

        return rowsAffected > 0
                ? loggedInCustomer
                : null;
    }
}