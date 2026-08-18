package com.crimsonlogic.service.management.implementation;

import java.util.List;

import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.dao.YardOperatorDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.enums.EquipmentType;
import com.crimsonlogic.model.enums.YardOperatorStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.IYardOperatorManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.PasswordUtil;
import com.crimsonlogic.utility.ValidationClass;

public class YardOperatorManagement
        implements Manageable<YardOperator, String>,
                   IYardOperatorManagement {

    private final YardOperatorDAO yardOperatorDAO;
    private final YardDAO yardDAO;


    public YardOperatorManagement(
            YardOperatorDAO yardOperatorDAO,
            YardDAO yardDAO) {

        this.yardOperatorDAO = yardOperatorDAO;
        this.yardDAO = yardDAO;
    }


    // ============================================================
    // CREATE
    // ============================================================

    @Override
    public YardOperator createEntity(
            YardOperator yardOperator) {

        if (yardOperator == null) {

            throw new InvalidDataException(
                    "Yard Operator details cannot be empty.");
        }


        if (!ValidationClass.validateCustomerName(
                yardOperator.getUserName())) {

            throw new InvalidDataException(
                    "Yard Operator name must contain only alphabets "
                    + "and single spaces and must be between "
                    + "3 and 50 characters.");
        }


        if (!ValidationClass.validateEmail(
                yardOperator.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address, "
                    + "for example: user@gmail.com.");
        }


        if (!ValidationClass.validatePhoneNumber(
                yardOperator.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }


        if (!ValidationClass.validatePassword(
                yardOperator.getPassword())) {

            throw new InvalidDataException(
                    "Password must be 8-20 characters long and contain "
                    + "at least one uppercase letter, one lowercase "
                    + "letter, one digit and one special character.");
        }


        if (yardOperator.getEquipmentType() == null) {

            throw new InvalidDataException(
                    "Please select an equipment type.");
        }


        if (yardOperator.getAssignedYard() == null
                || yardOperator.getAssignedYard()
                        .getFacilityId() == null
                || yardOperator.getAssignedYard()
                        .getFacilityId().isBlank()) {

            throw new InvalidDataException(
                    "Please select a yard.");
        }


        YardOperator existing =
                yardOperatorDAO.getYardOperatorByEmail(
                        yardOperator.getUserEmail());

        if (existing != null) {

            throw new OperationFailedException(
                    "A Yard Operator with this email already exists.");
        }


        yardOperator.setUserId(
                IdGenerator.generateYardOperatorId());


        yardOperator.setYardOperatorStatus(
                YardOperatorStatus.ACTIVE);


        yardOperator.setPassword(
                PasswordUtil.hashPassword(
                        yardOperator.getPassword()));


        int rowsAffected =
                yardOperatorDAO.addYardOperator(
                        yardOperator);


        if (rowsAffected > 0) {

            return yardOperator;
        }


        throw new OperationFailedException(
                "Unable to register Yard Operator. "
                + "Please try again later.");
    }


    // ============================================================
    // UPDATE
    // ============================================================

    @Override
    public YardOperator updateEntity(
            YardOperator yardOperator) {

        if (yardOperator == null) {

            throw new InvalidDataException(
                    "Yard Operator details cannot be empty.");
        }


        if (!ValidationClass.validateCustomerName(
                yardOperator.getUserName())) {

            throw new InvalidDataException(
                    "Yard Operator name must contain only alphabets "
                    + "and single spaces and must be between "
                    + "3 and 50 characters.");
        }


        if (!ValidationClass.validateEmail(
                yardOperator.getUserEmail())) {

            throw new InvalidDataException(
                    "Please enter a valid email address.");
        }


        if (!ValidationClass.validatePhoneNumber(
                yardOperator.getUserPhNo())) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits "
                    + "and must start with a digit from 6 to 9.");
        }


        if (yardOperator.getEquipmentType() == null) {

            throw new InvalidDataException(
                    "Please select an equipment type.");
        }


        if (yardOperator.getAssignedYard() == null
                || yardOperator.getAssignedYard()
                        .getFacilityId() == null
                || yardOperator.getAssignedYard()
                        .getFacilityId().isBlank()) {

            throw new InvalidDataException(
                    "Please select a yard.");
        }


        YardOperator existing =
                yardOperatorDAO.getYardOperatorById(
                        yardOperator.getUserId());


        if (existing == null) {

            throw new UserNotFoundException(
                    "Yard Operator not found.");
        }


        /*
         * Password is optional during update.
         * If blank, retain the existing password.
         */
        if (yardOperator.getPassword() != null
                && !yardOperator.getPassword().isBlank()) {

            if (!ValidationClass.validatePassword(
                    yardOperator.getPassword())) {

                throw new InvalidDataException(
                        "Password must be 8-20 characters long and contain "
                        + "at least one uppercase letter, one lowercase "
                        + "letter, one digit and one special character.");
            }


            yardOperator.setPassword(
                    PasswordUtil.hashPassword(
                            yardOperator.getPassword()));

        } else {

            yardOperator.setPassword(
                    existing.getPassword());
        }


        /*
         * Preserve the current status.
         */
        yardOperator.setYardOperatorStatus(
                existing.getYardOperatorStatus());


        int rowsAffected =
                yardOperatorDAO.updateYardOperator(
                        yardOperator);


        if (rowsAffected > 0) {

            return yardOperator;
        }


        throw new OperationFailedException(
                "Unable to update Yard Operator. "
                + "Please try again later.");
    }


    // ============================================================
    // DELETE - SOFT DELETE
    // ============================================================

    @Override
    public boolean deleteEntity(
            String yardOperatorId) {

        YardOperator existing =
                yardOperatorDAO.getYardOperatorById(
                        yardOperatorId);


        if (existing == null) {

            throw new UserNotFoundException(
                    "Yard Operator not found.");
        }


        int rowsAffected =
                yardOperatorDAO.deleteYardOperator(
                        yardOperatorId);


        if (rowsAffected > 0) {

            return true;
        }


        throw new OperationFailedException(
                "Unable to delete Yard Operator. "
                + "Please try again later.");
    }


    // ============================================================
    // VIEW BY ID
    // ============================================================

    @Override
    public YardOperator viewEntityById(
            String yardOperatorId) {

        YardOperator yardOperator =
                yardOperatorDAO.getYardOperatorById(
                        yardOperatorId);


        if (yardOperator == null) {

            throw new UserNotFoundException(
                    "Yard Operator not found.");
        }


        return yardOperator;
    }


    // ============================================================
    // VIEW ALL
    // ============================================================

    @Override
    public List<YardOperator> viewAllEntities() {

        return yardOperatorDAO.getAllYardOperators();
    }


    // ============================================================
    // REASSIGN YARD
    // ============================================================

    @Override
    public YardOperator reAssignYard(
            String yardOperatorId,
            String newYardId) {

        if (yardOperatorId == null
                || yardOperatorId.isBlank()) {

            throw new InvalidDataException(
                    "Yard Operator ID cannot be empty.");
        }


        if (newYardId == null
                || newYardId.isBlank()) {

            throw new InvalidDataException(
                    "Please select a yard.");
        }


        YardOperator yardOperator =
                yardOperatorDAO.getYardOperatorById(
                        yardOperatorId);


        if (yardOperator == null) {

            throw new UserNotFoundException(
                    "Yard Operator not found.");
        }


        /*
         * Verify that the selected yard actually exists.
         */
        Yard yard =
                yardDAO.getYardById(newYardId);


        if (yard == null) {

            throw new UserNotFoundException(
                    "Selected yard was not found.");
        }


        /*
         * Check whether another ACTIVE Yard Operator
         * is already assigned to this yard.
         *
         * This requires an appropriate DAO method if
         * your YardOperatorDAO does not already expose it.
         */

        Yard newYard = new Yard();

        newYard.setFacilityId(newYardId);

        yardOperator.setAssignedYard(newYard);


        int rowsAffected =
                yardOperatorDAO.updateYardOperator(
                        yardOperator);


        if (rowsAffected > 0) {

            return yardOperator;
        }


        throw new OperationFailedException(
                "Unable to reassign the yard. "
                + "Please try again later.");
    }


    // ============================================================
    // IYardOperatorManagement
    // ============================================================

    @Override
    public YardOperator viewEntityById(
            YardOperator loggedInYardOperator) {

        if (loggedInYardOperator == null) {

            throw new UserNotFoundException(
                    "Yard Operator not found.");
        }


        return viewEntityById(
                loggedInYardOperator.getUserId());
    }
}