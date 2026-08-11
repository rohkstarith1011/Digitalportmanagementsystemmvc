package com.crimsonlogic.service.management;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.dao.PortManagerDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.PortNotFoundException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.enums.PortManagerStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.user.PortManager;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class PortManagerManagement implements Manageable{

	private static Scanner scanner=new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);

	        PortDAO portDAO = session.getMapper(PortDAO.class);
	        List<Port> portList = portDAO.getAllPorts();

	        System.out.println("\n====================== AVAILABLE PORTS ======================\n");

	        System.out.printf("%-10s %-25s %-20s %-20s %-15s%n",
	                "PORT ID", "PORT NAME", "CITY", "COUNTRY", "STATUS");

	        System.out.println("--------------------------------------------------------------------------");

	        for (Port port : portList) {

	            System.out.printf("%-10s %-25s %-20s %-20s %-15s%n",
	                    port.getFacilityId(),
	                    port.getFacilityName(),
	                    port.getPortCity(),
	                    port.getPortCountry(),
	                    port.getPortStatus());

	        }

	        System.out.println("\n========== ADD PORT MANAGER ==========");

	        System.out.print("Enter Port Manager Name : ");
	        String portManagerName = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validatePortManagerName(portManagerName)) {
	            throw new InvalidDataException("Invalid Port Manager Name.");
	        }

	        System.out.print("Enter Email : ");
	        String portManagerEmail = scanner.nextLine().trim();

	        if (!ValidationClass.validateEmail(portManagerEmail)) {
	            throw new InvalidDataException("Invalid Email Address.");
	        }

	        System.out.print("Enter Phone Number : ");
	        String portManagerPhoneNo = scanner.nextLine().trim();

	        if (!ValidationClass.validatePhoneNumber(portManagerPhoneNo)) {
	            throw new InvalidDataException("Invalid Phone Number.");
	        }

	        System.out.print("Enter Password : ");
	        String password = scanner.nextLine().trim();

	        if (!ValidationClass.validatePassword(password)) {
	            throw new InvalidDataException("Invalid Password.");
	        }

	        System.out.print("Enter Port ID : ");
	        String portId = scanner.nextLine().trim().toUpperCase();
	        if (!ValidationClass.validatePortId(portId)) {
	            throw new InvalidDataException("Invalid Port ID.");
	        }
	        Port port = portDAO.getPortById(portId);

	        if (port == null) {
	            throw new PortNotFoundException("Port not found.");
	        }

	        PortManager portManager = new PortManager();

	        portManager.setUserId(IdGenerator.generatePortManagerId());
	        portManager.setUserName(portManagerName);
	        portManager.setUserEmail(portManagerEmail);
	        portManager.setUserPhNo(portManagerPhoneNo);
	        portManager.setPassword(password);
	        portManager.setManagedPort(port);
	        portManager.setPortManagerStatus(PortManagerStatus.ACTIVE);

	        int rows = portManagerDAO.addPortManager(portManager);

	        if (rows > 0) {

	            session.commit();

	            System.out.println("\nPort Manager Added Successfully.");
	            System.out.println("Generated Port Manager ID : " + portManager.getUserId());

	        } else {

	            System.out.println("\nUnable to Add Port Manager.");

	        }

	    } catch (InvalidDataException | PortNotFoundException exception) {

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

	        PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);
	        PortDAO portDAO = session.getMapper(PortDAO.class);

	        System.out.print("Enter Port Manager Id : ");
	        String portManagerId = scanner.nextLine().trim().toUpperCase();

	        PortManager portManager = portManagerDAO.getPortManagerById(portManagerId);

	        if (portManager == null) {
	            throw new UserNotFoundException("Port Manager not found.");
	        }

	        boolean exit = false;

	        while (!exit) {

	            System.out.println("\n========== UPDATE PORT MANAGER ==========");
	            System.out.println("Available Operations:");
	            System.out.println("1.NAME");
	            System.out.println("2.EMAIL");
	            System.out.println("3.PHONE");
	            System.out.println("4.PASSWORD");
	            System.out.println("5.SAVE");
	            System.out.println("6.CANCEL");

	            System.out.print("\nEnter Operation : ");

	            String operation = scanner.nextLine().trim().toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    System.out.print("Enter New Port Manager Name : ");
	                    String updateName = scanner.nextLine().trim().toUpperCase();

	                    try {

	                        if (ValidationClass.validatePortManagerName(updateName)) {
	                            portManager.setUserName(updateName);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Name must contain only alphabets and spaces (3-50 characters)."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "EMAIL":

	                    System.out.print("Enter New Email : ");
	                    String email = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validateEmail(email)) {
	                            portManager.setUserEmail(email);
	                            break;
	                        }

	                        throw new InvalidDataException("Invalid Email Address.");

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "PHONE":

	                    System.out.print("Enter New Phone Number : ");
	                    String phone = scanner.nextLine().trim();

	                    try {

	                        if (ValidationClass.validatePhoneNumber(phone)) {
	                            portManager.setUserPhNo(phone);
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
	                            portManager.setPassword(password);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Password must be 8-20 characters long and contain at least one uppercase letter, one digit and one special character."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                

	                case "SAVE":

	                    int rowsAffected = portManagerDAO.updatePortManager(portManager);

	                    if (rowsAffected > 0) {

	                        session.commit();
	                        System.out.println("\nPort Manager Updated Successfully.");

	                    } else {

	                        System.out.println("\nUnable to Update Port Manager.");

	                    }

	                    return;

	                case "CANCEL":

	                    System.out.println("\nUpdate Operation Cancelled.");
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
	public void reAssignPort() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        PortManagerDAO portManagerDAO =
	                session.getMapper(PortManagerDAO.class);

	        PortDAO portDAO =
	                session.getMapper(PortDAO.class);

	        System.out.print("Enter Port Manager ID : ");

	        String portManagerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validatePortManagerId(portManagerId)) {

	            throw new InvalidDataException(
	                    "Invalid Port Manager ID."
	            );

	        }

	        PortManager portManager =
	                portManagerDAO.getPortManagerById(portManagerId);

	        if (portManager == null) {

	            throw new UserNotFoundException(
	                    "Port Manager not found."
	            );

	        }

	        List<Port> portList =
	                portDAO.getAllPorts();

	        System.out.println(
	                "\n========== AVAILABLE PORTS ==========\n"
	        );

	        System.out.printf(
	                "%-10s %-25s %-20s %-20s %-15s%n",
	                "PORT ID",
	                "PORT NAME",
	                "CITY",
	                "COUNTRY",
	                "STATUS"
	        );

	        System.out.println(
	                "-------------------------------------------------------------------------------"
	        );

	        for (Port port : portList) {

	            System.out.printf(
	                    "%-10s %-25s %-20s %-20s %-15s%n",
	                    port.getFacilityId(),
	                    port.getFacilityName(),
	                    port.getPortCity(),
	                    port.getPortCountry(),
	                    port.getPortStatus()
	            );

	        }

	        System.out.print("\nEnter Port ID : ");

	        String portId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validatePortId(portId)) {

	            throw new InvalidDataException(
	                    "Invalid Port ID."
	            );

	        }

	        Port port =
	                portDAO.getPortById(portId);

	        if (port == null) {

	            throw new PortNotFoundException(
	                    "Port not found."
	            );

	        }

	        portManager.setManagedPort(port);

	        int rows =
	                portManagerDAO.updatePortManager(portManager);

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Port."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nPort Assigned Successfully."
	        );

	    } catch (InvalidDataException |
	             UserNotFoundException |
	             PortNotFoundException |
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

	        PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);

	        System.out.print("Enter Port Manager ID : ");
	        String portManagerId = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validatePortManagerId(portManagerId)) {
	            throw new InvalidDataException("Invalid Port Manager ID.");
	        }

	        PortManager portManager = portManagerDAO.getPortManagerById(portManagerId);

	        if (portManager == null) {
	            throw new UserNotFoundException("Port Manager not found.");
	        }

	        int rowsAffected = portManagerDAO.deletePortManager(PortManagerStatus.INACTIVE);

	        if (rowsAffected > 0) {

	            session.commit();
	            System.out.println("\nPort Manager Deleted Successfully.");

	        } else {

	            System.out.println("\nUnable to Delete Port Manager.");

	        }

	    } catch (InvalidDataException | UserNotFoundException exception) {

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

	        PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);

	        System.out.print("Enter Port Manager ID : ");
	        String portManagerId = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validatePortManagerId(portManagerId)) {
	            throw new InvalidDataException("Invalid Port Manager ID.");
	        }

	        PortManager portManager = portManagerDAO.getPortManagerById(portManagerId);

	        if (portManager == null) {
	            throw new UserNotFoundException("Port Manager not found.");
	        }

	        System.out.println("\n========== PORT MANAGER DETAILS ==========\n");

	        System.out.printf("%-25s : %s%n",
	                "Port Manager ID",
	                portManager.getUserId());

	        System.out.printf("%-25s : %s%n",
	                "Name",
	                portManager.getUserName());

	        System.out.printf("%-25s : %s%n",
	                "Email",
	                portManager.getUserEmail());

	        System.out.printf("%-25s : %s%n",
	                "Phone Number",
	                portManager.getUserPhNo());

	        System.out.printf("%-25s : %s%n",
	                "Managed Port",
	                portManager.getManagedPort() != null
	                        ? portManager.getManagedPort().getFacilityName()
	                        : "Not Assigned");

	        System.out.printf("%-25s : %s%n",
	                "Port ID",
	                portManager.getManagedPort() != null
	                        ? portManager.getManagedPort().getFacilityId()
	                        : "N/A");

	        System.out.printf("%-25s : %s%n",
	                "Manager Status",
	                portManager.getPortManagerStatus());

	        System.out.printf("%-25s : %s%n",
	                "Password",
	                "********");

	    } catch (InvalidDataException | UserNotFoundException exception) {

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

	        PortManagerDAO portManagerDAO = session.getMapper(PortManagerDAO.class);

	        List<PortManager> portManagerList = portManagerDAO.getAllPortManagers();

	        if (portManagerList.isEmpty()) {

	            System.out.println("\nNo Port Manager Records Found.");
	            return;

	        }

	        System.out.println("\n==================================== PORT MANAGER LIST ====================================\n");

	        System.out.printf("%-10s %-20s %-30s %-15s %-25s%n",
	                "ID",
	                "NAME",
	                "EMAIL",
	                "PHONE",
	                "ASSIGNED PORT");

	        System.out.println("--------------------------------------------------------------------------------------------");

	        for (PortManager portManager : portManagerList) {

	            System.out.printf("%-10s %-20s %-30s %-15s %-25s%n",
	                    portManager.getUserId(),
	                    portManager.getUserName(),
	                    portManager.getUserEmail(),
	                    portManager.getUserPhNo(),
	                    portManager.getManagedPort().getFacilityName());

	        }

	    } catch (Exception exception) {

	        System.out.println("Unable to Retrieve Port Manager Records.");

	    } finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	}
}
