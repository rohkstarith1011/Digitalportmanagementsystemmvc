package com.crimsonlogic.service.management;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.dao.YardOperatorDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.exception.YardNotFoundException;
import com.crimsonlogic.model.enums.EquipmentType;
import com.crimsonlogic.model.enums.YardOperatorStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class YardOperatorManagement implements Manageable{
	private static Scanner scanner=new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        YardOperatorDAO yardOperatorDAO = session.getMapper(YardOperatorDAO.class);

	        YardDAO yardDAO = session.getMapper(YardDAO.class);

	        System.out.println("\n========== ADD YARD OPERATOR ==========");

	        System.out.print("Enter Yard Operator Name : ");
	        String yardOperatorName = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardOperatorName(yardOperatorName)) {
	            throw new InvalidDataException("Invalid Yard Operator Name.");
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
	            		"Invalid Phone Number"+
	            		"Phone Number must contain exactly 10 digits and start with 6, 7, 8, or 9.\"\r\n"
	            		+ ".");
	        }

	        System.out.print("Enter Password : ");
	        String password = scanner.nextLine().trim();

	        if (!ValidationClass.validatePassword(password)) {
	            throw new InvalidDataException("Password must be 8-20 characters long and contain at least one uppercase letter, one digit and one special character.");
	        }

	        System.out.println("\n========== AVAILABLE EQUIPMENT TYPES ==========\n");

	        for (EquipmentType equipmentType : EquipmentType.values()) {
	            System.out.println(equipmentType);
	        }

	        System.out.print("\nEnter Equipment Type : ");

	        EquipmentType equipmentType;

	        try {

	            equipmentType = EquipmentType.valueOf(
	                    scanner.nextLine().trim().toUpperCase()
	            );

	        } catch (IllegalArgumentException exception) {

	            throw new InvalidDataException("Invalid Equipment Type.");

	        }

	        List<Yard> yardList = yardDAO.getAllYards();

	        System.out.println("\n========== AVAILABLE YARDS ==========\n");

	        System.out.printf("%-10s %-30s %-15s %-12s %-15s%n",
	                "YARD ID",
	                "YARD NAME",
	                "TYPE",
	                "CAPACITY",
	                "STATUS");

	        System.out.println("--------------------------------------------------------------------------------");

	        for (Yard yard : yardList) {

	            System.out.printf("%-10s %-30s %-15s %-12.0f %-15s%n",
	                    yard.getFacilityId(),
	                    yard.getFacilityName(),
	                    yard.getYardType(),
	                    yard.getYardTotalCapacity(),
	                    yard.getYardStatus());

	        }

	        System.out.print("\nEnter Yard ID : ");

	        String yardId = scanner.nextLine().trim().toUpperCase();

	        Yard yard = yardDAO.getYardById(yardId);

	        if (yard == null) {
	            throw new YardNotFoundException("Yard not found.");
	        }

	        YardOperator yardOperator = new YardOperator();

	        yardOperator.setUserId(IdGenerator.generateYardOperatorId());
	        yardOperator.setUserName(yardOperatorName);
	        yardOperator.setUserEmail(email);
	        yardOperator.setUserPhNo(phone);
	        yardOperator.setPassword(password);
	        yardOperator.setEquipmentType(equipmentType);
	        yardOperator.setAssignedYard(yard);
	        yardOperator.setYardOperatorStatus(YardOperatorStatus.ACTIVE);
	        try {

	            int rows = yardOperatorDAO.addYardOperator(yardOperator);

	            if (rows <= 0) {
	                throw new OperationFailedException("Unable to Add Yard Operator.");
	            }

	            session.commit();

	            System.out.println("\nYard Operator Added Successfully.");

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());

	        }

	    } catch (InvalidDataException |
	             YardNotFoundException exception) {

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

	        YardOperatorDAO yardOperatorDAO =
	                session.getMapper(YardOperatorDAO.class);

	        System.out.print("Enter Yard Operator ID : ");

	        String yardOperatorId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardOperatorId(yardOperatorId)) {

	            throw new InvalidDataException(
	                    "Invalid Yard Operator ID."
	            );

	        }

	        YardOperator yardOperator =
	                yardOperatorDAO.getYardOperatorById(yardOperatorId);

	        if (yardOperator == null) {

	            throw new UserNotFoundException(
	                    "Yard Operator not found."
	            );

	        }

	        while (true) {

	            System.out.println("\n========== UPDATE YARD OPERATOR ==========");

	            System.out.println("NAME");
	            System.out.println("EMAIL");
	            System.out.println("PHONE");
	            System.out.println("PASSWORD");
	            System.out.println("EQUIPMENT");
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

	                        if (!ValidationClass.validateYardOperatorName(name)) {

	                            throw new InvalidDataException(
	                                    "Invalid Yard Operator Name."
	                            );

	                        }

	                        yardOperator.setUserName(name);

	                        System.out.println(
	                                "Name Updated Successfully."
	                        );

	                    } catch (Exception exception) {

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

	                        yardOperator.setUserEmail(email);

	                        System.out.println(
	                                "Email Updated Successfully."
	                        );

	                    } catch (Exception exception) {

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

	                        yardOperator.setUserPhNo(phone);

	                        System.out.println(
	                                "Phone Number Updated Successfully."
	                        );

	                    } catch (Exception exception) {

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

	                        yardOperator.setPassword(password);

	                        System.out.println(
	                                "Password Updated Successfully."
	                        );

	                    } catch (Exception exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "EQUIPMENT":

	                    System.out.println(
	                            "\n========== AVAILABLE EQUIPMENT TYPES ==========\n"
	                    );

	                    for (EquipmentType equipmentType : EquipmentType.values()) {

	                        System.out.println(equipmentType);

	                    }

	                    try {

	                        System.out.print("\nEnter Equipment Type : ");

	                        EquipmentType equipmentType =
	                                EquipmentType.valueOf(
	                                        scanner.nextLine()
	                                                .trim()
	                                                .toUpperCase()
	                                );

	                        yardOperator.setEquipmentType(
	                                equipmentType
	                        );

	                        System.out.println(
	                                "Equipment Updated Successfully."
	                        );

	                    } catch (IllegalArgumentException exception) {

	                        System.out.println(
	                                "Invalid Equipment Type."
	                        );

	                    }

	                    break;

	                case "SAVE":

	                    try {

	                        int rows =
	                                yardOperatorDAO.updateYardOperator(
	                                        yardOperator
	                                );

	                        if (rows <= 0) {

	                            throw new OperationFailedException(
	                                    "Unable to Update Yard Operator."
	                            );

	                        }

	                        session.commit();

	                        System.out.println(
	                                "\nYard Operator Updated Successfully."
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
	public void reAssignYard() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        YardOperatorDAO yardOperatorDAO =
	                session.getMapper(YardOperatorDAO.class);

	        YardDAO yardDAO =
	                session.getMapper(YardDAO.class);

	        System.out.print("Enter Yard Operator ID : ");

	        String yardOperatorId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardOperatorId(yardOperatorId)) {

	            throw new InvalidDataException(
	                    "Invalid Yard Operator ID."
	            );

	        }

	        YardOperator yardOperator =
	                yardOperatorDAO.getYardOperatorById(yardOperatorId);

	        if (yardOperator == null) {

	            throw new UserNotFoundException(
	                    "Yard Operator not found."
	            );

	        }

	        List<Yard> yardList =
	                yardDAO.getAllYards();

	        System.out.println(
	                "\n========== AVAILABLE YARDS ==========\n"
	        );

	        System.out.printf(
	                "%-10s %-30s %-15s %-12s %-15s%n",
	                "YARD ID",
	                "YARD NAME",
	                "TYPE",
	                "CAPACITY",
	                "STATUS"
	        );

	        System.out.println(
	                "--------------------------------------------------------------------------------"
	        );

	        for (Yard yard : yardList) {

	            System.out.printf(
	                    "%-10s %-30s %-15s %-12.0f %-15s%n",
	                    yard.getFacilityId(),
	                    yard.getFacilityName(),
	                    yard.getYardType(),
	                    yard.getYardTotalCapacity(),
	                    yard.getYardStatus()
	            );

	        }

	        System.out.print("\nEnter Yard ID : ");

	        String yardId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardId(yardId)) {

	            throw new InvalidDataException(
	                    "Invalid Yard ID."
	            );

	        }

	        Yard yard =
	                yardDAO.getYardById(yardId);

	        if (yard == null) {

	            throw new YardNotFoundException(
	                    "Yard not found."
	            );

	        }

	        yardOperator.setAssignedYard(yard);

	        int rows =
	                yardOperatorDAO.updateYardOperator(yardOperator);

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Reassign Yard."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nYard Assigned Successfully."
	        );

	    } catch (InvalidDataException |
	             UserNotFoundException |
	             YardNotFoundException |
	             OperationFailedException exception) {

	        if (session != null) {

	            session.rollback();

	        }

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

	        YardOperatorDAO yardOperatorDAO =
	                session.getMapper(YardOperatorDAO.class);

	        System.out.print("Enter Yard Operator ID : ");

	        String yardOperatorId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardOperatorId(yardOperatorId)) {

	            throw new InvalidDataException(
	                    "Invalid Yard Operator ID."
	            );

	        }

	        YardOperator yardOperator =
	                yardOperatorDAO.getYardOperatorById(yardOperatorId);

	        if (yardOperator == null) {

	            throw new UserNotFoundException(
	                    "Yard Operator not found."
	            );

	        }

	        if (yardOperator.getYardOperatorStatus()
	                == YardOperatorStatus.INACTIVE) {

	            throw new OperationFailedException(
	                    "Yard Operator is already inactive."
	            );

	        }

	        System.out.print(
	                "Are you sure you want to deactivate this Yard Operator? (YES/NO): "
	        );

	        String confirmation =
	                scanner.nextLine().trim().toUpperCase();

	        if (!confirmation.equals("YES")) {

	            System.out.println(
	                    "\nDelete Operation Cancelled."
	            );

	            return;

	        }

	        int rows =
	                yardOperatorDAO.deleteYardOperator(
	                        yardOperatorId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Deactivate Yard Operator."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nYard Operator Deactivated Successfully."
	        );

	    } catch (InvalidDataException |
	             UserNotFoundException |
	             OperationFailedException exception) {

	        if (session != null) {

	            session.rollback();

	        }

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

	        YardOperatorDAO yardOperatorDAO =
	                session.getMapper(YardOperatorDAO.class);

	        System.out.print("Enter Yard Operator ID : ");

	        String yardOperatorId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateYardOperatorId(yardOperatorId)) {

	            throw new InvalidDataException(
	                    "Invalid Yard Operator ID."
	            );

	        }

	        YardOperator yardOperator =
	                yardOperatorDAO.getYardOperatorById(yardOperatorId);

	        if (yardOperator == null) {

	            throw new UserNotFoundException(
	                    "Yard Operator not found."
	            );

	        }

	        System.out.println("\n========== YARD OPERATOR DETAILS ==========\n");

	        System.out.printf("%-25s : %s%n",
	                "Yard Operator ID",
	                yardOperator.getUserId());

	        System.out.printf("%-25s : %s%n",
	                "Name",
	                yardOperator.getUserName());

	        System.out.printf("%-25s : %s%n",
	                "Email",
	                yardOperator.getUserEmail());

	        System.out.printf("%-25s : %s%n",
	                "Phone Number",
	                yardOperator.getUserPhNo());

	        System.out.printf("%-25s : %s%n",
	                "Equipment Type",
	                yardOperator.getEquipmentType());

	        System.out.printf("%-25s : %s%n",
	                "Assigned Yard",
	                yardOperator.getAssignedYard() != null
	                        ? yardOperator.getAssignedYard().getFacilityName()
	                        : "Not Assigned");

	        System.out.printf("%-25s : %s%n",
	                "Yard ID",
	                yardOperator.getAssignedYard() != null
	                        ? yardOperator.getAssignedYard().getFacilityId()
	                        : "N/A");

	        System.out.printf("%-25s : %s%n",
	                "Operator Status",
	                yardOperator.getYardOperatorStatus());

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
		// TODO Auto-generated method stub
		
	}
}
