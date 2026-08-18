package com.crimsonlogic.service.management.implementation;



import org.springframework.stereotype.Service;

import com.crimsonlogic.dao.AdminDAO;
import com.crimsonlogic.dao.CustomerDAO;
import com.crimsonlogic.dao.CustomsOfficerDAO;
import com.crimsonlogic.dao.PortManagerDAO;
import com.crimsonlogic.dao.YardOperatorDAO;

import com.crimsonlogic.model.implementationclasses.user.Admin;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
import com.crimsonlogic.model.implementationclasses.user.PortManager;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;
import com.crimsonlogic.service.management.interfaces.IAuthenticationService;
import com.crimsonlogic.utility.PasswordUtil;

/**
 * Provides authentication operations for all supported user roles.
 *
 * <p>The service validates the supplied credentials and delegates
 * role-specific authentication to the corresponding DAO.</p>
 */

public class AuthenticationService
        implements IAuthenticationService {

    private AdminDAO adminDAO;
    private CustomerDAO customerDAO;
    private PortManagerDAO portManagerDAO;
    private YardOperatorDAO yardOperatorDAO;
    private CustomsOfficerDAO customsOfficerDAO;

    /**
     * Creates an authentication service with the required
     * role-specific DAO dependencies.
     *
     * @param adminDAO DAO used to authenticate administrators
     * @param customerDAO DAO used to authenticate customers
     * @param portManagerDAO DAO used to authenticate Port Managers
     * @param yardOperatorDAO DAO used to authenticate Yard Operators
     * @param customsOfficerDAO DAO used to authenticate Customs Officers
     */
    public AuthenticationService(
            AdminDAO adminDAO,
            CustomerDAO customerDAO,
            PortManagerDAO portManagerDAO,
            YardOperatorDAO yardOperatorDAO,
            CustomsOfficerDAO customsOfficerDAO) {

        this.adminDAO = adminDAO;
        this.customerDAO = customerDAO;
        this.portManagerDAO = portManagerDAO;
        this.yardOperatorDAO = yardOperatorDAO;
        this.customsOfficerDAO = customsOfficerDAO;
    }

    /**
     * Authenticates a user using the supplied email, password,
     * and selected role.
     *
     * <p>The authentication process delegates the credentials to
     * the DAO corresponding to the selected role. For roles that
     * use password hashing, the supplied password is verified
     * against the stored encrypted password.</p>
     *
     * @param email email address supplied during login
     * @param password password supplied during login
     * @param role role selected by the user during login
     * @return authenticated user object when the credentials are valid;
     *         otherwise null
     */
    @Override
    public Object authenticate(
            String email,
            String password,
            String role) {

        if (email == null ||
                password == null ||
                role == null) {

            return null;
        }

        email = email.trim();

        switch (role) {

            case "ADMIN":

                Admin admin = new Admin();

                admin.setUserEmail(email);
                admin.setPassword(password);

                return adminDAO.authenticate(admin);

            case "PORT_MANAGER":

                PortManager portManager =
                        portManagerDAO.getPortManagerByEmail(email);

                if (portManager != null &&
                        PasswordUtil.verifyPassword(
                                password,
                                portManager.getPassword())) {

                    return portManager;
                }

                return null;

            case "YARD_OPERATOR":

                YardOperator yardOperator =
                        yardOperatorDAO.getYardOperatorByEmail(email);

                if (yardOperator != null &&
                        PasswordUtil.verifyPassword(
                                password,
                                yardOperator.getPassword())) {

                    return yardOperator;
                }

                return null;

            case "CUSTOMS_OFFICER":

                CustomsOfficer customsOfficer =
                        customsOfficerDAO.getCustomsOfficerByEmail(email);

                if (customsOfficer != null &&
                        PasswordUtil.verifyPassword(
                                password,
                                customsOfficer.getPassword())) {

                    return customsOfficer;
                }

                return null;

            case "CUSTOMER":

                Customer customer =
                        customerDAO.getCustomerByEmail(email);

                if (customer != null &&
                        PasswordUtil.verifyPassword(
                                password,
                                customer.getPassword())) {

                    return customer;
                }

                return null;

            default:

                return null;
        }
    }
}
