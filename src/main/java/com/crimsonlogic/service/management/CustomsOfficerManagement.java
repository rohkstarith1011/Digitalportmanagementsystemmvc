package com.crimsonlogic.service.management;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.CustomsOfficerDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.enums.CustomsOfficerStatus;
import com.crimsonlogic.model.enums.InspectionZone;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class CustomsOfficerManagement implements Manageable {
	private Scanner scanner = new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        System.out.println(
	                "\n========== ADD CUSTOMS OFFICER =========="
	        );

	        System.out.print("Enter Customs Officer Name : ");

	        String customsOfficerName =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomsOfficerName(customsOfficerName)) {

	            throw new InvalidDataException(
	                    "Invalid Customs Officer Name."
	            );

	        }

	        System.out.print("Enter Email : ");

	        String email =
	                scanner.nextLine().trim();

	        if (!ValidationClass.validateEmail(email)) {

	            throw new InvalidDataException(
	                    "Invalid Email Address."
	            );

	        }

	        System.out.print("Enter Phone Number : ");

	        String phone =
	                scanner.nextLine().trim();

	        if (!ValidationClass.validatePhoneNumber(phone)) {

	            throw new InvalidDataException(
	                    "Phone Number must contain exactly 10 digits and start with 6, 7, 8, or 9."
	            );

	        }

	        System.out.print("Enter Password : ");

	        String password =
	                scanner.nextLine().trim();

	        if (!ValidationClass.validatePassword(password)) {

	            throw new InvalidDataException(
	                    "Password must be 8-20 characters long and contain at least one uppercase letter, one digit and one special character."
	            );

	        }

	        System.out.print("Enter License Number : ");

	        String licenseNumber =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateLicenseNumber(licenseNumber)) {

	            throw new InvalidDataException(
	                    "Invalid License Number."
	            );

	        }

	        System.out.println(
	                "\n========== AVAILABLE INSPECTION ZONES ==========\n"
	        );

	        for (InspectionZone zone : InspectionZone.values()) {

	            System.out.println(zone);

	        }

	        System.out.print("\nEnter Inspection Zone : ");

	        InspectionZone inspectionZone;

	        try {

	            inspectionZone =
	                    InspectionZone.valueOf(
	                            scanner.nextLine()
	                                    .trim()
	                                    .toUpperCase()
	                    );

	        } catch (IllegalArgumentException exception) {

	            throw new InvalidDataException(
	                    "Invalid Inspection Zone."
	            );

	        }

	        CustomsOfficer customsOfficer =
	                new CustomsOfficer();

	        customsOfficer.setUserId(
	                IdGenerator.generateCustomsOfficerId()
	        );

	        customsOfficer.setUserName(
	                customsOfficerName
	        );

	        customsOfficer.setUserEmail(
	                email
	        );

	        customsOfficer.setUserPhNo(
	                phone
	        );

	        customsOfficer.setPassword(
	                password
	        );

	        customsOfficer.setLicenseNumber(
	                licenseNumber
	        );

	        customsOfficer.setInspectionZone(
	                inspectionZone
	        );

	        customsOfficer.setCustomsOfficerStatus(
	                CustomsOfficerStatus.ACTIVE
	        );

	        try {

	            int rows =
	                    customsOfficerDAO.addCustomsOfficer(
	                            customsOfficer
	                    );

	            if (rows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Add Customs Officer."
	                );

	            }

	            session.commit();

	            System.out.println(
	                    "\nCustoms Officer Added Successfully."
	            );

	        } catch (OperationFailedException exception) {

	            session.rollback();

	            System.out.println(
	                    exception.getMessage()
	            );

	        }

	    } catch (InvalidDataException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

	    } finally {

	        if (session != null) {

	            session.close();

	        }

	    }

	}
	public void reAssignInspectionZone() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        System.out.print("Enter Customs Officer ID : ");

	        String customsOfficerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomsOfficerId(customsOfficerId)) {

	            throw new InvalidDataException(
	                    "Invalid Customs Officer ID."
	            );

	        }

	        CustomsOfficer customsOfficer =
	                customsOfficerDAO.getCustomsOfficerById(
	                        customsOfficerId
	                );

	        if (customsOfficer == null) {

	            throw new UserNotFoundException(
	                    "Customs Officer not found."
	            );

	        }

	        System.out.println(
	                "\n========== AVAILABLE INSPECTION ZONES ==========\n"
	        );

	        InspectionZone[] zones =
	                InspectionZone.values();

	        for (int i = 0; i < zones.length; i++) {

	            System.out.println(
	                    (i + 1) + ". " + zones[i]
	            );

	        }

	        try {

	            System.out.print("\nEnter Choice : ");

	            int choice =
	                    Integer.parseInt(
	                            scanner.nextLine().trim()
	                    );

	            if (choice < 1 ||
	                    choice > zones.length) {

	                throw new InvalidDataException(
	                        "Invalid Inspection Zone."
	                );

	            }

	            customsOfficer.setInspectionZone(
	                    zones[choice - 1]
	            );

	            int rows =
	                    customsOfficerDAO.updateCustomsOfficer(
	                            customsOfficer
	                    );

	            if (rows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Reassign Inspection Zone."
	                );

	            }

	            session.commit();

	            System.out.println(
	                    "\nInspection Zone Reassigned Successfully."
	            );

	        } catch (InvalidDataException |
	                 OperationFailedException exception) {

	            session.rollback();

	            System.out.println(
	                    exception.getMessage()
	            );

	        }

	    } catch (InvalidDataException |
	             UserNotFoundException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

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

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        System.out.print("Enter Customs Officer ID : ");

	        String customsOfficerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomsOfficerId(customsOfficerId)) {

	            throw new InvalidDataException(
	                    "Invalid Customs Officer ID."
	            );

	        }

	        CustomsOfficer customsOfficer =
	                customsOfficerDAO.getCustomsOfficerById(customsOfficerId);

	        if (customsOfficer == null) {

	            throw new UserNotFoundException(
	                    "Customs Officer not found."
	            );

	        }

	        while (true) {

	            System.out.println(
	                    "\n========== UPDATE CUSTOMS OFFICER =========="
	            );

	            System.out.println("NAME");
	            System.out.println("EMAIL");
	            System.out.println("PHONE");
	            System.out.println("PASSWORD");
	            System.out.println("LICENSE NUMBER");
	            System.out.println("SAVE");
	            System.out.println("CANCEL");

	            System.out.print("\nEnter Operation : ");

	            String operation =
	                    scanner.nextLine().trim().toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    try {

	                        System.out.print("Enter New Name : ");

	                        String name =
	                                scanner.nextLine().trim().toUpperCase();

	                        if (!ValidationClass.validateCustomsOfficerName(name)) {

	                            throw new InvalidDataException(
	                                    "Invalid Customs Officer Name."
	                            );

	                        }

	                        customsOfficer.setUserName(name);

	                        System.out.println(
	                                "Name Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "EMAIL":

	                    try {

	                        System.out.print("Enter New Email : ");

	                        String email =
	                                scanner.nextLine().trim();

	                        if (!ValidationClass.validateEmail(email)) {

	                            throw new InvalidDataException(
	                                    "Invalid Email Address."
	                            );

	                        }

	                        customsOfficer.setUserEmail(email);

	                        System.out.println(
	                                "Email Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "PHONE":

	                    try {

	                        System.out.print("Enter New Phone Number : ");

	                        String phone =
	                                scanner.nextLine().trim();

	                        if (!ValidationClass.validatePhoneNumber(phone)) {

	                            throw new InvalidDataException(
	                                    "Invalid Phone Number."
	                            );

	                        }

	                        customsOfficer.setUserPhNo(phone);

	                        System.out.println(
	                                "Phone Number Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "PASSWORD":

	                    try {

	                        System.out.print("Enter New Password : ");

	                        String password =
	                                scanner.nextLine().trim();

	                        if (!ValidationClass.validatePassword(password)) {

	                            throw new InvalidDataException(
	                                    "Invalid Password."
	                            );

	                        }

	                        customsOfficer.setPassword(password);

	                        System.out.println(
	                                "Password Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "LICENSE NUMBER":

	                    try {

	                        System.out.print("Enter New License Number : ");

	                        String license =
	                                scanner.nextLine().trim().toUpperCase();

	                        if (!ValidationClass.validateLicenseNumber(license)) {

	                            throw new InvalidDataException(
	                                    "Invalid License Number."
	                            );

	                        }

	                        customsOfficer.setLicenseNumber(
	                                license
	                        );

	                        System.out.println(
	                                "License Number Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "SAVE":

	                    try {

	                        int rows =
	                                customsOfficerDAO.updateCustomsOfficer(
	                                        customsOfficer
	                                );

	                        if (rows <= 0) {

	                            throw new OperationFailedException(
	                                    "Unable to Update Customs Officer."
	                            );

	                        }

	                        session.commit();

	                        System.out.println(
	                                "\nCustoms Officer Updated Successfully."
	                        );

	                    } catch (OperationFailedException exception) {

	                        session.rollback();

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    return;

	                case "CANCEL":

	                    System.out.println(
	                            "\nUpdate Operation Cancelled."
	                    );

	                    return;

	                default:

	                    System.out.println(
	                            "\nInvalid Operation."
	                    );

	            }

	        }

	    } catch (InvalidDataException |
	             UserNotFoundException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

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

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        System.out.print("Enter Customs Officer ID : ");

	        String customsOfficerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomsOfficerId(customsOfficerId)) {

	            throw new InvalidDataException(
	                    "Invalid Customs Officer ID."
	            );

	        }

	        CustomsOfficer customsOfficer =
	                customsOfficerDAO.getCustomsOfficerById(
	                        customsOfficerId
	                );

	        if (customsOfficer == null) {

	            throw new UserNotFoundException(
	                    "Customs Officer not found."
	            );

	        }

	        try {

	            if (customsOfficer.getCustomsOfficerStatus()
	                    == CustomsOfficerStatus.INACTIVE) {

	                throw new OperationFailedException(
	                        "Customs Officer is already inactive."
	                );

	            }

	            int rows =
	                    customsOfficerDAO.deleteCustomsOfficer(
	                            customsOfficerId
	                    );

	            if (rows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Delete Customs Officer."
	                );

	            }

	            session.commit();

	            System.out.println(
	                    "\nCustoms Officer Deleted Successfully."
	            );

	        } catch (OperationFailedException exception) {

	            session.rollback();

	            System.out.println(
	                    exception.getMessage()
	            );

	        }

	    } catch (InvalidDataException |
	             UserNotFoundException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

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

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        System.out.print("Enter Customs Officer ID : ");

	        String customsOfficerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCustomsOfficerId(customsOfficerId)) {

	            throw new InvalidDataException(
	                    "Invalid Customs Officer ID."
	            );

	        }

	        CustomsOfficer customsOfficer =
	                customsOfficerDAO.getCustomsOfficerById(
	                        customsOfficerId
	                );

	        if (customsOfficer == null) {

	            throw new UserNotFoundException(
	                    "Customs Officer not found."
	            );

	        }

	        System.out.println(
	                "\n========== CUSTOMS OFFICER DETAILS ==========\n"
	        );

	        System.out.printf("%-25s : %s%n",
	                "Customs Officer ID",
	                customsOfficer.getUserId());

	        System.out.printf("%-25s : %s%n",
	                "Name",
	                customsOfficer.getUserName());

	        System.out.printf("%-25s : %s%n",
	                "Email",
	                customsOfficer.getUserEmail());

	        System.out.printf("%-25s : %s%n",
	                "Phone Number",
	                customsOfficer.getUserPhNo());

	        System.out.printf("%-25s : %s%n",
	                "License Number",
	                customsOfficer.getLicenseNumber());

	        System.out.printf("%-25s : %s%n",
	                "Inspection Zone",
	                customsOfficer.getInspectionZone());

	        System.out.printf("%-25s : %s%n",
	                "Officer Status",
	                customsOfficer.getCustomsOfficerStatus());

	        System.out.printf("%-25s : %s%n",
	                "Password",
	                "********");

	    } catch (InvalidDataException |
	             UserNotFoundException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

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

	        CustomsOfficerDAO customsOfficerDAO =
	                session.getMapper(CustomsOfficerDAO.class);

	        List<CustomsOfficer> customsOfficers =
	                customsOfficerDAO.getAllCustomsOfficers();

	        if (customsOfficers == null || customsOfficers.isEmpty()) {

	            System.out.println(
	                    "\nNo Customs Officers Found."
	            );

	            return;

	        }

	        System.out.println(
	                "\n============================== CUSTOMS OFFICERS ==============================\n"
	        );

	        System.out.printf(
	                "%-10s %-20s %-30s %-15s %-15s %-15s %-12s%n",
	                "ID",
	                "NAME",
	                "EMAIL",
	                "PHONE",
	                "LICENSE",
	                "ZONE",
	                "STATUS"
	        );

	        System.out.println(
	                "---------------------------------------------------------------------------------------------------------------"
	        );

	        for (CustomsOfficer customsOfficer : customsOfficers) {

	            System.out.printf(
	                    "%-10s %-20s %-30s %-15s %-15s %-15s %-12s%n",
	                    customsOfficer.getUserId(),
	                    customsOfficer.getUserName(),
	                    customsOfficer.getUserEmail(),
	                    customsOfficer.getUserPhNo(),
	                    customsOfficer.getLicenseNumber(),
	                    customsOfficer.getInspectionZone(),
	                    customsOfficer.getCustomsOfficerStatus()
	            );

	        }

	    } finally {

	        if (session != null) {

	            session.close();

	        }

	    }

	}
}
