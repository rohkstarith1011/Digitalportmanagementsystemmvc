package com.crimsonlogic.service.management;


import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.CustomerDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;


public class CustomerManagement implements Manageable {

    private static Scanner scanner=new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

	        System.out.println("\n========== CUSTOMER REGISTRATION ==========");

	        System.out.print("Enter Customer Name : ");
	        String customerName = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomerName(customerName)) {
	            throw new InvalidDataException(
	            		"Customer Name must contain only alphabets and spaces (3-50 characters)."
	            		);
	        }

	        System.out.print("Enter Email : ");
	        String email = scanner.nextLine().trim();

	        if (!ValidationClass.validateEmail(email)) {
	            throw new InvalidDataException("Invalid Email Address.");
	        }

	        System.out.print("Enter Phone Number : ");
	        String phone = scanner.nextLine().trim();

	        if (!ValidationClass.validatePhoneNumber(phone)) {
	            throw new InvalidDataException(
	            		"Phone Number must contain exactly 10 digits and start with 6, 7, 8, or 9."
	            		);
	        }

	        System.out.print("Enter Password : ");
	        String password = scanner.nextLine().trim();

	        if (!ValidationClass.validatePassword(password)) {
	            throw new InvalidDataException(
	            		 "Password must be 8-20 characters long and contain at least one upper case letter, one digit and one special character."
	            		);
	        }

	        System.out.print("Enter GST Number : ");
	        String gstNumber = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateGSTNumber(gstNumber)) {
	            throw new InvalidDataException("Invalid GST Number.");
	        }

	        System.out.print("Enter Company Name : ");
	        String companyName = scanner.nextLine().trim();

	        if (!ValidationClass.validateCompanyName(companyName)) {
	            throw new InvalidDataException("Invalid Company Name.");
	        }

	        Customer customer = new Customer();

	        customer.setUserId(IdGenerator.generateCustomerId());
	        customer.setUserName(customerName);
	        customer.setUserEmail(email);
	        customer.setUserPhNo(phone);
	        customer.setPassword(password);
	        customer.setGstNumber(gstNumber);
	        customer.setCompanyName(companyName);

	        try {

	            int rows = customerDAO.addCustomer(customer);

	            if (rows <= 0) {
	                throw new OperationFailedException("Unable to Register Customer.");
	            }

	            session.commit();

	            System.out.println("\nCustomer Registered Successfully.");
	            
	            System.out.println(
	                    "\nCustomer Registered Successfully."
	            );

	            System.out.println(
	                    "Customer ID : "
	                            + customer.getUserId()
	            );

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());

	        }

	    } catch (InvalidDataException exception) {

	        System.out.println(exception.getMessage());

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	}

	@Override
	public void updateEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

	        System.out.print("Enter Customer Id : ");
	        String customerId = scanner.nextLine().trim().toUpperCase();

	        Customer customer = customerDAO.getCustomerById(customerId);

	        if (customer == null) {
	            throw new UserNotFoundException("Customer not found.");
	        }

	        boolean exit = false;

	        while (!exit) {

	            System.out.println("\n========== UPDATE CUSTOMER ==========");
	            System.out.println("Available Operations:");
	            System.out.println("NAME");
	            System.out.println("EMAIL");
	            System.out.println("PHONE");
	            System.out.println("PASSWORD");
	            System.out.println("GST");
	            System.out.println("COMPANY");
	            System.out.println("SAVE");
	            System.out.println("CANCEL");

	            System.out.print("\nEnter Operation : ");

	            String operation = scanner.nextLine().trim().toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    System.out.print("Enter New Customer Name : ");
	                    String updateCustomerName = scanner.nextLine().trim().toUpperCase();

	                    try {

	                        if (ValidationClass.validateCustomerName(updateCustomerName)) {
	                            customer.setUserName(updateCustomerName);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Customer Name must contain only alphabets and spaces (3-50 characters)."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "EMAIL":

	                    System.out.print("Enter New Customer Email : ");
	                    String customerEmail = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validateEmail(customerEmail)) {
	                            customer.setUserEmail(customerEmail);
	                            break;
	                        }

	                        throw new InvalidDataException("Invalid Email Address.");

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "PHONE":

	                    System.out.print("Enter New Phone Number : ");
	                    String customerPhNo = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validatePhoneNumber(customerPhNo)) {
	                            customer.setUserPhNo(customerPhNo);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Phone Number must contain exactly 10 digits and start with 6, 7, 8, or 9."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "PASSWORD":

	                    System.out.print("Enter New Password : ");
	                    String password = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validatePassword(password)) {
	                            customer.setPassword(password);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Password must be 8-20 characters long and contain at least one upper case letter, one digit and one special character."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "GST":

	                    System.out.print("Enter New GST Number : ");
	                    String gstNumber = scanner.nextLine().trim().toUpperCase();

	                    try {

	                        if (ValidationClass.validateGSTNumber(gstNumber)) {
	                            customer.setGstNumber(gstNumber);
	                            break;
	                        }

	                        throw new InvalidDataException("Invalid GST Number.");

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "COMPANY":

	                    System.out.print("Enter New Company Name : ");
	                    String companyName = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validateCompanyName(companyName)) {
	                            customer.setCompanyName(companyName);
	                            break;
	                        }

	                        throw new InvalidDataException("Invalid Company Name.");

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "SAVE":

	                    try {

	                        int rowsAffected = customerDAO.updateCustomer(customer);

	                        if (rowsAffected <= 0) {
	                            throw new OperationFailedException("Failed to Update Customer Profile.");
	                        }

	                        session.commit();

	                        System.out.println("\nCustomer Profile Updated Successfully.");

	                    } catch (OperationFailedException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    exit = true;
	                    return;

	                case "CANCEL":

	                    System.out.println("\nUpdate Operation Cancelled.");
	                    exit = true;
	                    return;

	                default:

	                    System.out.println("\nInvalid Operation. Please Try Again.");

	            }

	        }

	    } catch (UserNotFoundException exception) {

	        System.out.println(exception.getMessage());

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }
	}

	@Override
	public void deleteEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

	        System.out.print("Enter Customer ID : ");
	        String customerId = scanner.nextLine().trim().toUpperCase();

	        Customer customer = customerDAO.getCustomerById(customerId);

	        if (customer == null) {
	            throw new UserNotFoundException("Customer not found.");
	        }

	        try {

	            int rowsAffected = customerDAO.deleteCustomer(customerId);

	            if (rowsAffected <= 0) {
	                throw new OperationFailedException("Unable to Delete Customer.");
	            }

	            session.commit();

	            System.out.println("\nCustomer Deleted Successfully.");

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());

	        }

	    } catch (UserNotFoundException exception) {

	        System.out.println(exception.getMessage());

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	}

	@Override
	public void viewEntityById() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

	        System.out.print("Enter Customer ID : ");
	        String customerId = scanner.nextLine().trim().toUpperCase();

	        Customer customer = customerDAO.getCustomerById(customerId);

	        if (customer == null) {
	            throw new UserNotFoundException("Customer not found.");
	        }

	        System.out.println("\n========== CUSTOMER DETAILS ==========\n");

	        System.out.println("Customer ID      : " + customer.getUserId());
	        System.out.println("Customer Name    : " + customer.getUserName());
	        System.out.println("Email            : " + customer.getUserEmail());
	        System.out.println("Phone Number     : " + customer.getUserPhNo());
	        System.out.println("GST Number       : " + customer.getGstNumber());
	        System.out.println("Company Name     : " + customer.getCompanyName());

	    } catch (UserNotFoundException exception) {

	        System.out.println(exception.getMessage());

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	}

	@Override
	public void viewAllEntities() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

	        List<Customer> customerList = customerDAO.getAllCustomers();

	        if (customerList.isEmpty()) {
	            throw new UserNotFoundException("No Customers Found.");
	        }

	        System.out.println("\n========================== ALL CUSTOMERS ==========================\n");

	        System.out.printf("%-10s %-25s %-30s %-15s %-20s %-25s%n",
	                "ID",
	                "NAME",
	                "EMAIL",
	                "PHONE",
	                "GST NUMBER",
	                "COMPANY");

	        System.out.println("---------------------------------------------------------------------------------------------------------------");

	        for (Customer customer : customerList) {

	            System.out.printf("%-10s %-25s %-30s %-15s %-20s %-25s%n",
	                    customer.getUserId(),
	                    customer.getUserName(),
	                    customer.getUserEmail(),
	                    customer.getUserPhNo(),
	                    customer.getGstNumber(),
	                    customer.getCompanyName());

	        }

	    } catch (UserNotFoundException exception) {

	        System.out.println(exception.getMessage());

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	}
//    public void customerAnalytics() {
//
//        int choice;
//
//        while (true) {
//
//            System.out.println(
//                    "\n===== CUSTOMER ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Total Customers"
//            );
//
//            System.out.println(
//                    "2. Display Customer Names"
//            );
//
//            System.out.println(
//                    "3. Distinct Email Domains"
//            );
//
//            System.out.println(
//                    "0. Back"
//            );
//
//            System.out.print(
//                    "Enter Choice : "
//            );
//
//            choice = scanner.nextInt();
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.println(
//                            "\nTotal Customers : "
//                                    + customerMap.size()
//                    );
//
//                    break;
//
//                case 2:
//
//                    System.out.println(
//                            "\nCustomer Names"
//                    );
//
//                    customerMap.values()
//                            .stream()
//                            .map(
//                                    Customer::getUserName
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 3:
//
//                    System.out.println(
//                            "\nDistinct Email Domains"
//                    );
//
//                    customerMap.values()
//                            .stream()
//                            .map(
//                                    customer ->
//                                            customer.getUserEmail()
//                                                    .substring(
//                                                            customer.getUserEmail()
//                                                                    .indexOf("@") + 1
//                                                    )
//                            )
//                            .distinct()
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 0:
//
//                    return;
//
//                default:
//
//                    System.out.println(
//                            "Invalid Choice"
//                    );
//            }
//
//        }
//    }
}

