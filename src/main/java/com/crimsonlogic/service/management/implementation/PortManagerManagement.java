package com.crimsonlogic.service.management.implementation;

import java.util.List;

import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.dao.PortManagerDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.enums.PortManagerStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.user.PortManager;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.IPortManagerManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.PasswordUtil;
import com.crimsonlogic.utility.ValidationClass;

public class PortManagerManagement
        implements Manageable<PortManager, String>,
                   IPortManagerManagement {

    private final PortManagerDAO portManagerDAO;
    private final PortDAO portDAO;
    
    public PortManagerManagement(
            PortManagerDAO portManagerDAO,
            PortDAO portDAO) {

        this.portManagerDAO = portManagerDAO;
        this.portDAO = portDAO;
    }


    // ============================================================
    // CREATE
    // ============================================================

    @Override
    public PortManager createEntity(PortManager portManager) {

        if (portManager == null) {

            throw new InvalidDataException(
                    "Port Manager details cannot be empty.");
        }

        if (!ValidationClass.validateCustomerName(
                portManager.getUserName())) {

            throw new InvalidDataException(
                    "Port Manager name must contain only alphabets "
                    + "and single spaces and must be between "
                    + "3 and 50 characters.");
        }

        if (!ValidationClass.validateEmail(
                portManager.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address, "
                    + "for example: user@gmail.com.");
        }

        if (!ValidationClass.validatePhoneNumber(
                portManager.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }

        if (!ValidationClass.validatePassword(
                portManager.getPassword())) {

            throw new InvalidDataException(
                    "Password must be 8-20 characters long and contain "
                    + "at least one uppercase letter, one lowercase "
                    + "letter, one digit and one special character.");
        }


        /*
         * Check whether a Port Manager with the same
         * email already exists.
         */
        PortManager existing =
                portManagerDAO.getPortManagerByEmail(
                        portManager.getUserEmail());

        if (existing != null) {

            throw new OperationFailedException(
                    "A Port Manager with this email already exists.");
        }


        /*
         * Generate Port Manager ID.
         *
         * Use the same IdGenerator method already used
         * in your project for Port Manager IDs.
         */
        portManager.setUserId(
                IdGenerator.generatePortManagerId());


        /*
         * New Port Managers are ACTIVE.
         */
        portManager.setPortManagerStatus(
                PortManagerStatus.ACTIVE);


        /*
         * Hash password before storing it.
         */
        portManager.setPassword(
                PasswordUtil.hashPassword(
                        portManager.getPassword()));


        int rowsAffected =
                portManagerDAO.addPortManager(
                        portManager);

        if (rowsAffected > 0) {

            return portManager;
        }

        throw new OperationFailedException(
                "Unable to register Port Manager. "
                + "Please try again later.");
    }


    // ============================================================
    // UPDATE
    // ============================================================

    @Override
    public PortManager updateEntity(
            PortManager portManager) {

        if (portManager == null) {

            throw new InvalidDataException(
                    "Port Manager details cannot be empty.");
        }

        if (!ValidationClass.validateCustomerName(
                portManager.getUserName())) {

            throw new InvalidDataException(
                    "Port Manager name must contain only alphabets "
                    + "and single spaces and must be between "
                    + "3 and 50 characters.");
        }

        if (!ValidationClass.validateEmail(
                portManager.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address.");
        }

        if (!ValidationClass.validatePhoneNumber(
                portManager.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }


        PortManager existing =
                portManagerDAO.getPortManagerById(
                        portManager.getUserId());

        if (existing == null) {

            throw new UserNotFoundException(
                    "Port Manager not found.");
        }


        /*
         * If a new password is supplied, validate and hash it.
         *
         * Otherwise retain the existing password.
         */
        if (portManager.getPassword() != null
                && !portManager.getPassword().isBlank()) {

            if (!ValidationClass.validatePassword(
                    portManager.getPassword())) {

                throw new InvalidDataException(
                        "Password must be 8-20 characters long and contain "
                        + "at least one uppercase letter, one lowercase "
                        + "letter, one digit and one special character.");
            }

            portManager.setPassword(
                    PasswordUtil.hashPassword(
                            portManager.getPassword()));

        } else {

            portManager.setPassword(
                    existing.getPassword());
        }


        /*
         * Preserve the existing status.
         */
        portManager.setPortManagerStatus(
                existing.getPortManagerStatus());


        int rowsAffected =
                portManagerDAO.updatePortManager(
                        portManager);

        if (rowsAffected > 0) {

            return portManager;
        }

        throw new OperationFailedException(
                "Unable to update Port Manager. "
                + "Please try again later.");
    }


    // ============================================================
    // DELETE - SOFT DELETE
    // ============================================================

    @Override
    public boolean deleteEntity(String portManagerId) {

        PortManager existing =
                portManagerDAO.getPortManagerById(
                        portManagerId);

        if (existing == null) {

            throw new UserNotFoundException(
                    "Port Manager not found.");
        }


        int rowsAffected =
                portManagerDAO.deletePortManager(
                        portManagerId,
                        PortManagerStatus.INACTIVE);

        if (rowsAffected > 0) {

            return true;
        }

        throw new OperationFailedException(
                "Unable to delete Port Manager. "
                + "Please try again later.");
    }


    // ============================================================
    // VIEW BY ID
    // ============================================================

    @Override
    public PortManager viewEntityById(
            String portManagerId) {

        PortManager portManager =
                portManagerDAO.getPortManagerById(
                        portManagerId);

        if (portManager == null) {

            throw new UserNotFoundException(
                    "Port Manager not found.");
        }

        return portManager;
    }


    // ============================================================
    // VIEW ALL
    // ============================================================

    @Override
    public List<PortManager> viewAllEntities() {

        return portManagerDAO.getAllPortManagers();
    }


    // ============================================================
    // REASSIGN PORT
    // ============================================================

    @Override
    public PortManager reAssignPort(
            String portManagerId,
            String newPortId) {

        if (portManagerId == null
                || portManagerId.isBlank()) {

            throw new InvalidDataException(
                    "Port Manager ID cannot be empty.");
        }

        if (newPortId == null
                || newPortId.isBlank()) {

            throw new InvalidDataException(
                    "Please select a port.");
        }


        /*
         * Get the active Port Manager.
         */
        PortManager portManager =
                portManagerDAO.getPortManagerById(
                        portManagerId);

        if (portManager == null) {

            throw new UserNotFoundException(
                    "Port Manager not found.");
        }


        /*
         * Check whether the selected port is already
         * assigned to another ACTIVE Port Manager.
         */
        PortManager existingManager =
                portManagerDAO.getActivePortManagerByPortId(
                        newPortId);

        if (existingManager != null
                && !existingManager.getUserId()
                        .equals(portManagerId)) {

            throw new OperationFailedException(
                    "The selected port is already assigned "
                    + "to another active Port Manager.");
        }


        /*
         * Create a Port object containing the selected
         * Port ID.
         *
         * updatePortManager() only needs
         * managedPort.facilityId for the port assignment.
         */
        Port newPort = new Port();

        newPort.setFacilityId(newPortId);

        portManager.setManagedPort(newPort);


        /*
         * Reuse existing UPDATE operation.
         */
        int rowsAffected =
                portManagerDAO.updatePortManager(
                        portManager);

        if (rowsAffected > 0) {

            return portManager;
        }

        throw new OperationFailedException(
                "Unable to reassign the port. "
                + "Please try again later.");
    }

    @Override
    public PortManager viewEntityById(
            PortManager loggedInPortManager) {

        if (loggedInPortManager == null) {

            throw new UserNotFoundException(
                    "Port Manager not found.");
        }

        return viewEntityById(
                loggedInPortManager.getUserId());
    }
}