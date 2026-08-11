package com.crimsonlogic.service.operations;

import com.crimsonlogic.dao.AdminDAO;
import com.crimsonlogic.dao.CustomerDAO;
import com.crimsonlogic.dao.PortManagerDAO;
import com.crimsonlogic.dao.YardOperatorDAO;
import com.crimsonlogic.exception.AuthenticationFailedException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.model.implementationclasses.user.Admin;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.model.implementationclasses.user.PortManager;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;
import com.crimsonlogic.dao.CustomsOfficerDAO;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
import org.apache.ibatis.session.SqlSession;

import java.util.Scanner;

public class AuthenticationOperation {

    private final Scanner scanner = new Scanner(System.in);

    public Admin authenticateAdmin() {

        SqlSession session = null;

        try {

            session = MyBatisUtil.getSqlSessionFactory().openSession();

            AdminDAO adminDAO = session.getMapper(AdminDAO.class);

            System.out.println("\n========== ADMIN LOGIN ==========\n");

            String adminEmail;

            while (true) {

                System.out.print("Enter Admin Email : ");
                adminEmail = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validateEmail(adminEmail)) {
                        throw new InvalidDataException("Invalid Email Format.");
                    }



                } catch (InvalidDataException e) {

                    System.out.println(e.getMessage());
                }
                break;
            }

            String password;

            while (true) {

                System.out.print("Enter Password : ");
                password = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validatePassword(password)) {
                        throw new InvalidDataException(
                                "Password must be 8-20 characters and contain at least one letter and one digit."
                        );
                    }

                    

                } catch (InvalidDataException e) {

                    System.out.println(e.getMessage());

                }
                break;
            }

            Admin admin = new Admin();
            admin.setUserEmail(adminEmail);
            admin.setPassword(password);

            Admin authenticatedAdmin = adminDAO.authenticate(admin);

            if (authenticatedAdmin == null) {
                throw new AuthenticationFailedException("Invalid Email or Password.");
            }

            System.out.println("\nLogin Successful.");
            System.out.println("Welcome " + authenticatedAdmin.getUserName() + " !!");

            return authenticatedAdmin;

        } catch (AuthenticationFailedException e) {

            System.out.println(e.getMessage());

        } finally {

            if (session != null) {
                session.close();
            }

        }

        return null;
    }
    public PortManager authenticatePortManager() {

        SqlSession session = null;

        try {

            session = MyBatisUtil.getSqlSessionFactory().openSession();

            PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);

            System.out.println("\n========== PORT MANAGER LOGIN ==========\n");

            String email;

            while (true) {

                System.out.print("Enter Email : ");
                email = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validateEmail(email)) {
                        throw new InvalidDataException("Invalid Email Format.");
                    }

                    

                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;
            }

            String password;

            while (true) {

                System.out.print("Enter Password : ");
                password = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validatePassword(password)) {
                        throw new InvalidDataException("Invalid Password Format.");
                    }

                    

                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;
            }

            PortManager portManager = new PortManager();

            portManager.setUserEmail(email);
            portManager.setPassword(password);

            PortManager authenticatedPortManager =
                    portManagerDAO.authenticate(portManager);

            if (authenticatedPortManager == null) {
                throw new AuthenticationFailedException("Invalid Email or Password.");
            }

            System.out.println("\nLogin Successful.");
            System.out.println("Welcome " +
                    authenticatedPortManager.getUserName() + " !!");

            return authenticatedPortManager;

        } catch (AuthenticationFailedException exception) {

            System.out.println(exception.getMessage());

        } finally {

            if (session != null) {
                session.close();
            }

        }

        return null;
    }
    public YardOperator authenticateYardOperator() {
    	SqlSession session = null;

        try {

            session = MyBatisUtil.getSqlSessionFactory().openSession();

            YardOperatorDAO yardOperatorDAO = session.getMapper(YardOperatorDAO.class);

            System.out.println("\n========== PORT MANAGER LOGIN ==========\n");

            String email;

            while (true) {

                System.out.print("Enter Email : ");
                email = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validateEmail(email)) {
                        throw new InvalidDataException("Invalid Email Format.");
                    }

                    

                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;
            }

            String password;

            while (true) {

                System.out.print("Enter Password : ");
                password = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validatePassword(password)) {
                        throw new InvalidDataException("Invalid Password ");
                    }

                    

                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;
            }

            YardOperator yardOperator = new YardOperator();

            yardOperator.setUserEmail(email);
            yardOperator.setPassword(password);

            YardOperator authenticatedYardOperator =
                    yardOperatorDAO.authenticate(yardOperator);

            if (authenticatedYardOperator == null) {
                throw new AuthenticationFailedException("Invalid Email or Password.");
            }

            System.out.println("\nLogin Successful.");
            System.out.println("Welcome " +
                    authenticatedYardOperator.getUserName() + " !!");

            return authenticatedYardOperator;

        } catch (AuthenticationFailedException exception) {

            System.out.println(exception.getMessage());

        } finally {

            if (session != null) {
                session.close();
            }

        }

        return null;
    }
    public Customer authenticateCustomer() {

        SqlSession session = null;

        try {

            session = MyBatisUtil.getSqlSessionFactory().openSession();

            CustomerDAO customerDAO = session.getMapper(CustomerDAO.class);

            System.out.println("\n========== CUSTOMER LOGIN ==========\n");

            String email;

            while (true) {

                System.out.print("Enter Email : ");
                email = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validateEmail(email)) {
                        throw new InvalidDataException("Invalid Email ");
                    }

          

                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;
            }

            String password;

            while (true) {

                System.out.print("Enter Password : ");
                password = scanner.nextLine().trim();

                try {

                    if (!ValidationClass.validatePassword(password)) {
                        throw new InvalidDataException(
                                " Invalid Password."
                        );
                    }
                } catch (InvalidDataException exception) {

                    System.out.println(exception.getMessage());

                }
                break;

            }

            Customer customer = new Customer();

            customer.setUserEmail(email);
            customer.setPassword(password);

            Customer authenticatedCustomer = customerDAO.authenticate(customer);

            if (authenticatedCustomer == null) {
                throw new AuthenticationFailedException("Invalid Email or Password.");
                
            }

            System.out.println("\nLogin Successful.");
            System.out.println("Welcome " + authenticatedCustomer.getUserName() + " !!");

            return authenticatedCustomer;

        } catch (AuthenticationFailedException exception) {

            System.out.println(exception.getMessage());

        } finally {

            if (session != null) {
                session.close();
            }

        }

        return null;
    }
    
    public CustomsOfficer authenticateCustomsOfficer() {

        SqlSession session = null;

        try {

            session =
                    MyBatisUtil.getSqlSessionFactory()
                            .openSession();

            CustomsOfficerDAO customsOfficerDAO =
                    session.getMapper(
                            CustomsOfficerDAO.class
                    );

            System.out.println(
                    "\n========== CUSTOMS OFFICER LOGIN ==========\n"
            );

            String email;

            while (true) {

                System.out.print("Enter Email : ");

                email =
                        scanner.nextLine()
                                .trim();

                try {

                    if (!ValidationClass.validateEmail(email)) {

                        throw new InvalidDataException(
                                "Invalid Email Format."
                        );
                    }

                    break;

                } catch (InvalidDataException exception) {

                    System.out.println(
                            exception.getMessage()
                    );
                }
            }


            String password;

            while (true) {

                System.out.print("Enter Password : ");

                password =
                        scanner.nextLine()
                                .trim();

                try {

                    if (!ValidationClass.validatePassword(password)) {

                        throw new InvalidDataException(
                                "Invalid Password Format."
                        );
                    }

                    break;

                } catch (InvalidDataException exception) {

                    System.out.println(
                            exception.getMessage()
                    );
                }
            }


            CustomsOfficer customsOfficer =
                    new CustomsOfficer();

            customsOfficer.setUserEmail(email);

            customsOfficer.setPassword(password);


            CustomsOfficer authenticatedCustomsOfficer =
                    customsOfficerDAO.authenticate(
                            customsOfficer
                    );


            if (authenticatedCustomsOfficer == null) {

                throw new AuthenticationFailedException(
                        "Invalid Email or Password."
                );
            }


            System.out.println(
                    "\nLogin Successful."
            );

            System.out.println(
                    "Welcome "
                            + authenticatedCustomsOfficer.getUserName()
                            + " !!"
            );

            return authenticatedCustomsOfficer;


        } catch (AuthenticationFailedException exception) {

            System.out.println(
                    exception.getMessage()
            );

        } finally {

            if (session != null) {

                session.close();
            }
        }

        return null;
    }
}