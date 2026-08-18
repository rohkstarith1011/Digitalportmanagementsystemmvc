package com.crimsonlogic.dao;


import com.crimsonlogic.model.implementationclasses.user.Customer;

import java.util.List;

public interface CustomerDAO {

    int addCustomer(Customer customer);

    int updateCustomer(Customer customer);

    int deleteCustomer(String customerId);

    Customer getCustomerById(String customerId);

    Customer getCustomerByName(String customerName);

    List<Customer> getAllCustomers();

    Customer getCustomerByEmail(String userEmail);
    
    Customer authenticate(Customer customer);
    
    String getCustomerStatusByEmail(String userEmail);

    int reactivateCustomer(Customer customer);

}