package com.crimsonlogic.service.management;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.ContainerDAO;
import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.exception.ContainerNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.PortNotFoundException;
import com.crimsonlogic.exception.YardNotFoundException;
import com.crimsonlogic.model.enums.ContainerType;
import com.crimsonlogic.model.enums.YardStatus;
import com.crimsonlogic.model.enums.YardType;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class YardManagement implements Manageable {
	private static Scanner scanner = new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        PortDAO portDAO =
	                session.getMapper(
	                        PortDAO.class
	                );

	        System.out.println(
	                "\n========== ADD YARD ==========\n"
	        );

	        /*
	         * ============================
	         * YARD NAME
	         * ============================
	         */

	        System.out.print(
	                "Enter Yard Name : "
	        );

	        String yardName =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateYardName(
	                yardName
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Yard Name."
	            );

	        }

	        /*
	         * ============================
	         * YARD TYPE
	         * ============================
	         */

	        System.out.println(
	                "\n========== YARD TYPES ==========\n"
	        );

	        for (YardType type : YardType.values()) {

	            System.out.println(
	                    type
	            );

	        }

	        System.out.print(
	                "\nEnter Yard Type : "
	        );

	        String typeInput =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        YardType yardType;

	        try {

	            yardType =
	                    YardType.valueOf(
	                            typeInput
	                    );

	        } catch (IllegalArgumentException exception) {

	            throw new InvalidDataException(
	                    "Invalid Yard Type."
	            );

	        }

	        /*
	         * ============================
	         * YARD CAPACITY
	         * ============================
	         */

	        System.out.print(
	                "Enter Yard Capacity : "
	        );

	        String capacityInput =
	                scanner.nextLine()
	                        .trim();

	        double yardCapacity;

	        try {

	            yardCapacity =
	                    Double.parseDouble(
	                            capacityInput
	                    );

	        } catch (NumberFormatException exception) {

	            throw new InvalidDataException(
	                    "Invalid Yard Capacity."
	            );

	        }

	        if (yardCapacity <= 0) {

	            throw new InvalidDataException(
	                    "Yard Capacity must be greater than zero."
	            );

	        }

	        /*
	         * ============================
	         * PORT VALIDATION
	         * ============================
	         */

	        System.out.print(
	                "Enter Port ID : "
	        );

	        String portId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validatePortId(
	                portId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Port ID."
	            );

	        }

	        Port port =
	                portDAO.getPortById(
	                        portId
	                );

	        if (port == null) {

	            throw new PortNotFoundException(
	                    "Port not found."
	            );

	        }

	        /*
	         * ============================
	         * CREATE YARD
	         * ============================
	         */

	        Yard yard =
	                new Yard();

	        yard.setFacilityId(
	                IdGenerator.generateYardId()
	        );

	        yard.setFacilityName(
	                yardName
	        );

	        yard.setFacilityLocation(
	                portId
	        );

	        yard.setYardTotalCapacity(
	                yardCapacity
	        );

	        yard.setYardType(
	                yardType
	        );

	        yard.setYardStatus(
	                YardStatus.AVAILABLE
	        );

	        yard.setPort(
	                port
	        );

	        /*
	         * ============================
	         * INSERT
	         * ============================
	         */

	        int rows =
	                yardDAO.addYard(
	                        yard
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Add Yard."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nYard Added Successfully."
	        );

	        System.out.println(
	                "Yard ID : "
	                        + yard.getFacilityId()
	        );

	    } catch (InvalidDataException |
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
	public void updateEntity() {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        PortDAO portDAO =
	                session.getMapper(
	                        PortDAO.class
	                );

	        System.out.println(
	                "\n========== UPDATE YARD ==========\n"
	        );

	        System.out.print(
	                "Enter Yard ID : "
	        );

	        String yardId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateYardId(
	                yardId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Yard ID."
	            );

	        }

	        Yard yard =
	                yardDAO.getYardById(
	                        yardId
	                );

	        if (yard == null) {

	            throw new YardNotFoundException(
	                    "Yard not found."
	            );

	        }

	        while (true) {

	            System.out.println(
	                    "\n========== UPDATE YARD =========="
	            );

	            System.out.println(
	                    "NAME"
	            );

	            System.out.println(
	                    "TYPE"
	            );

	            System.out.println(
	                    "CAPACITY"
	            );

	            System.out.println(
	                    "PORT"
	            );

	            System.out.println(
	                    "STATUS"
	            );

	            System.out.println(
	                    "SAVE"
	            );

	            System.out.println(
	                    "CANCEL"
	            );

	            System.out.print(
	                    "\nEnter Operation : "
	            );

	            String operation =
	                    scanner.nextLine()
	                            .trim()
	                            .toUpperCase();

	            switch (operation) {

	                /*
	                 * ============================
	                 * NAME
	                 * ============================
	                 */

	                case "NAME":

	                    try {

	                        System.out.print(
	                                "Enter New Yard Name : "
	                        );

	                        String yardName =
	                                scanner.nextLine()
	                                        .trim()
	                                        .toUpperCase();

	                        if (!ValidationClass.validateYardName(
	                                yardName
	                        )) {

	                            throw new InvalidDataException(
	                                    "Invalid Yard Name."
	                            );

	                        }

	                        yard.setFacilityName(
	                                yardName
	                        );

	                        System.out.println(
	                                "Yard Name Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                /*
	                 * ============================
	                 * TYPE
	                 * ============================
	                 */

	                case "TYPE":

	                    try {

	                        System.out.println(
	                                "\nAvailable Yard Types:"
	                        );

	                        for (YardType type :
	                                YardType.values()) {

	                            System.out.println(
	                                    type
	                            );

	                        }

	                        System.out.print(
	                                "\nEnter New Yard Type : "
	                        );

	                        String typeInput =
	                                scanner.nextLine()
	                                        .trim()
	                                        .toUpperCase();

	                        YardType yardType;

	                        try {

	                            yardType =
	                                    YardType.valueOf(
	                                            typeInput
	                                    );

	                        } catch (
	                                IllegalArgumentException exception) {

	                            throw new InvalidDataException(
	                                    "Invalid Yard Type."
	                            );

	                        }

	                        yard.setYardType(
	                                yardType
	                        );

	                        System.out.println(
	                                "Yard Type Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                /*
	                 * ============================
	                 * CAPACITY
	                 * ============================
	                 */

	                case "CAPACITY":

	                    try {

	                        System.out.print(
	                                "Enter New Yard Capacity : "
	                        );

	                        String capacityInput =
	                                scanner.nextLine()
	                                        .trim();

	                        double capacity;

	                        try {

	                            capacity =
	                                    Double.parseDouble(
	                                            capacityInput
	                                    );

	                        } catch (
	                                NumberFormatException exception) {

	                            throw new InvalidDataException(
	                                    "Invalid Yard Capacity."
	                            );

	                        }

	                        if (capacity <= 0) {

	                            throw new InvalidDataException(
	                                    "Yard Capacity must be greater than zero."
	                            );

	                        }

	                        yard.setYardTotalCapacity(
	                                capacity
	                        );

	                        System.out.println(
	                                "Yard Capacity Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                /*
	                 * ============================
	                 * PORT
	                 * ============================
	                 */

	                case "PORT":

	                    try {

	                        System.out.print(
	                                "Enter New Port ID : "
	                        );

	                        String portId =
	                                scanner.nextLine()
	                                        .trim()
	                                        .toUpperCase();

	                        if (!ValidationClass.validatePortId(
	                                portId
	                        )) {

	                            throw new InvalidDataException(
	                                    "Invalid Port ID."
	                            );

	                        }

	                        Port port =
	                                portDAO.getPortById(
	                                        portId
	                                );

	                        if (port == null) {

	                            throw new PortNotFoundException(
	                                    "Port not found."
	                            );

	                        }

	                        yard.setFacilityLocation(
	                                portId
	                        );

	                        yard.setPort(
	                                port
	                        );

	                        System.out.println(
	                                "Yard Port Updated Successfully."
	                        );

	                    } catch (InvalidDataException |
	                             PortNotFoundException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                /*
	                 * ============================
	                 * STATUS
	                 * ============================
	                 */

	                case "STATUS":

	                    try {

	                        System.out.println(
	                                "\nAvailable Yard Status:"
	                        );

	                        for (YardStatus status :
	                                YardStatus.values()) {

	                            System.out.println(
	                                    status
	                            );

	                        }

	                        System.out.print(
	                                "\nEnter New Yard Status : "
	                        );

	                        String statusInput =
	                                scanner.nextLine()
	                                        .trim()
	                                        .toUpperCase();

	                        YardStatus yardStatus;

	                        try {

	                            yardStatus =
	                                    YardStatus.valueOf(
	                                            statusInput
	                                    );

	                        } catch (
	                                IllegalArgumentException exception) {

	                            throw new InvalidDataException(
	                                    "Invalid Yard Status."
	                            );

	                        }

	                        yard.setYardStatus(
	                                yardStatus
	                        );

	                        System.out.println(
	                                "Yard Status Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                /*
	                 * ============================
	                 * SAVE
	                 * ============================
	                 */

	                case "SAVE":

	                    int rows =
	                            yardDAO.updateYard(
	                                    yard
	                            );

	                    if (rows <= 0) {

	                        throw new OperationFailedException(
	                                "Unable to Update Yard."
	                        );

	                    }

	                    session.commit();

	                    System.out.println(
	                            "\nYard Updated Successfully."
	                    );

	                    return;

	                /*
	                 * ============================
	                 * CANCEL
	                 * ============================
	                 */

	                case "CANCEL":

	                    System.out.println(
	                            "\nUpdate Cancelled."
	                    );

	                    return;

	                default:

	                    System.out.println(
	                            "\nInvalid Operation."
	                    );

	            }

	        }

	    } catch (InvalidDataException |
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

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        System.out.println(
	                "\n========== DELETE YARD ==========\n"
	        );

	        System.out.print(
	                "Enter Yard ID : "
	        );

	        String yardId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateYardId(
	                yardId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Yard ID."
	            );

	        }

	        Yard yard =
	                yardDAO.getYardById(
	                        yardId
	                );

	        if (yard == null) {

	            throw new YardNotFoundException(
	                    "Yard not found."
	            );

	        }

	        if (yard.getYardStatus()
	                == YardStatus.MAINTENANCE) {

	            throw new OperationFailedException(
	                    "Yard is already under maintenance."
	            );

	        }

	        if (yard.getContainers() != null &&
	                !yard.getContainers().isEmpty()) {

	            throw new OperationFailedException(
	                    "Cannot delete a Yard containing Containers."
	            );

	        }

	        int rows =
	                yardDAO.deleteYard(
	                        yardId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Delete Yard."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nYard Deleted Successfully."
	        );

	    } catch (InvalidDataException |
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
	public void viewEntityById() {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        System.out.println(
	                "\n========== VIEW YARD ==========\n"
	        );

	        System.out.print(
	                "Enter Yard ID : "
	        );

	        String yardId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateYardId(
	                yardId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Yard ID."
	            );

	        }

	        Yard yard =
	                yardDAO.getYardById(
	                        yardId
	                );

	        if (yard == null) {

	            throw new YardNotFoundException(
	                    "Yard not found."
	            );

	        }

	        System.out.println(
	                "\n================ YARD DETAILS ================\n"
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Yard ID",
	                yard.getFacilityId()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Yard Name",
	                yard.getFacilityName()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Yard Type",
	                yard.getYardType()
	        );

	        System.out.printf(
	                "%-20s : %.2f%n",
	                "Total Capacity",
	                yard.getYardTotalCapacity()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Yard Status",
	                yard.getYardStatus()
	        );

	        if (yard.getPort() != null) {

	            System.out.printf(
	                    "%-20s : %s%n",
	                    "Port ID",
	                    yard.getPort()
	                            .getFacilityId()
	            );

	            System.out.printf(
	                    "%-20s : %s%n",
	                    "Port Name",
	                    yard.getPort()
	                            .getFacilityName()
	            );

	            System.out.printf(
	                    "%-20s : %s%n",
	                    "Port City",
	                    yard.getPort()
	                            .getPortCity()
	            );

	            System.out.printf(
	                    "%-20s : %s%n",
	                    "Port Country",
	                    yard.getPort()
	                            .getPortCountry()
	            );

	        } else {

	            System.out.printf(
	                    "%-20s : %s%n",
	                    "Port",
	                    "Not Assigned"
	            );

	        }

	    } catch (InvalidDataException |
	             YardNotFoundException exception) {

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

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        List<Yard> yardList =
	                yardDAO.getAllYards();

	        if (yardList == null ||
	                yardList.isEmpty()) {

	            throw new YardNotFoundException(
	                    "No Yards Found."
	            );

	        }

	        System.out.println(
	                "\n============================== ALL YARDS ==============================\n"
	        );

	        System.out.printf(
	                "%-10s %-25s %-15s %-15s %-18s %-15s%n",
	                "ID",
	                "NAME",
	                "TYPE",
	                "CAPACITY",
	                "STATUS",
	                "PORT"
	        );

	        System.out.println(
	                "------------------------------------------------------------------------------------------------"
	        );

	        for (Yard yard : yardList) {

	            String portId =
	                    yard.getPort() != null
	                            ? yard.getPort().getFacilityId()
	                            : "N/A";

	            System.out.printf(
	                    "%-10s %-25s %-15s %-15.2f %-18s %-15s%n",
	                    yard.getFacilityId(),
	                    yard.getFacilityName(),
	                    yard.getYardType(),
	                    yard.getYardTotalCapacity(),
	                    yard.getYardStatus(),
	                    portId
	            );

	        }

	    } catch (YardNotFoundException exception) {

	        System.out.println(
	                exception.getMessage()
	        );

	    } finally {

	        if (session != null) {

	            session.close();

	        }

	    }

	}
	
	public void assignContainerToYard(
	        String containerId,
	        String portId
	) {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(
	                        ContainerDAO.class
	                );

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        System.out.println(
	                "\n========== ASSIGN CONTAINER TO YARD ==========\n"
	        );

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        containerId =
	                containerId
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateContainerId(
	                containerId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(
	                        containerId
	                );

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        if (container.getYard() != null) {

	            throw new OperationFailedException(
	                    "Container is already assigned to a Yard."
	            );

	        }

	        /*
	         * ============================
	         * PORT VALIDATION
	         * ============================
	         */

	        portId =
	                portId
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validatePortId(
	                portId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Port ID."
	            );

	        }

	        /*
	         * ============================
	         * DETERMINE YARD TYPE
	         * ============================
	         */

	        YardType requiredYardType;

	     

	        ContainerType containerType =
	                container.getContainerType();

	        switch (containerType) {

	            case DRY:

	                requiredYardType =
	                        YardType.DRY;

	                break;

	            case REEFER:

	                requiredYardType =
	                        YardType.REEFER;

	                break;

	            case HAZARDOUS:

	                requiredYardType =
	                        YardType.HAZARDOUS;

	                break;

	            case EMPTY:

	                requiredYardType =
	                        YardType.EMPTY;

	                break;

	            default:

	                throw new OperationFailedException(
	                        "No compatible Yard Type found for Container Type."
	                );
	        }

	        /*
	         * ============================
	         * FIND COMPATIBLE YARDS
	         * ============================
	         */

	        List<Yard> yardList =
	                yardDAO.getAvailableYardsByPortAndType(
	                        portId,
	                        requiredYardType
	                );

	        if (yardList == null ||
	                yardList.isEmpty()) {

	            throw new OperationFailedException(
	                    "No compatible Yard is available at the selected Port."
	            );

	        }

	        /*
	         * ============================
	         * SELECT YARD
	         * ============================
	         */

	        Yard selectedYard = null;

	        for (Yard yard : yardList) {

	            if (yard.getYardStatus()
	                    != YardStatus.AVAILABLE) {

	                continue;

	            }

	            double usedCapacity =
	                    yardDAO.getUsedCapacity(
	                            yard.getFacilityId()
	                    );

	            double remainingCapacity =
	                    yard.getYardTotalCapacity()
	                            - usedCapacity;

	            if (remainingCapacity >=
	                    container.getMaxCapacity()) {

	                selectedYard = yard;

	                break;

	            }

	        }

	        if (selectedYard == null) {

	            throw new OperationFailedException(
	                    "No Yard has sufficient remaining capacity."
	            );

	        }

	        /*
	         * ============================
	         * ASSIGN CONTAINER
	         * ============================
	         */

	        int rows =
	                containerDAO.assignYard(
	                        containerId,
	                        selectedYard.getFacilityId()
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Container to Yard."
	            );

	        }
	        
	        double updatedUsedCapacity =
	                yardDAO.getUsedCapacity(
	                        selectedYard.getFacilityId()
	                );

	        double updatedRemainingCapacity =
	                selectedYard.getYardTotalCapacity()
	                        - updatedUsedCapacity;

	        if (updatedRemainingCapacity <= 0) {

	            selectedYard.setYardStatus(
	                    YardStatus.FULL
	            );

	            int yardRows =
	                    yardDAO.updateYard(
	                            selectedYard
	                    );

	            if (yardRows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Update Yard Status."
	                );

	            }

	        }

	        session.commit();

	        System.out.println(
	                "\nContainer Assigned to Yard Successfully."
	        );

	        System.out.println(
	                "Container ID : "
	                        + containerId
	        );

	        System.out.println(
	                "Yard ID      : "
	                        + selectedYard.getFacilityId()
	        );

	        System.out.println(
	                "Yard Name    : "
	                        + selectedYard.getFacilityName()
	        );

	    } catch (InvalidDataException |
	             ContainerNotFoundException |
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
	
	public void removeContainerFromYard(
	        String containerId
	) {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(
	                        ContainerDAO.class
	                );

	        YardDAO yardDAO =
	                session.getMapper(
	                        YardDAO.class
	                );

	        System.out.println(
	                "\n========== REMOVE CONTAINER FROM YARD ==========\n"
	        );

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        containerId =
	                containerId
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateContainerId(
	                containerId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(
	                        containerId
	                );

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        /*
	         * ============================
	         * YARD VALIDATION
	         * ============================
	         */

	        if (container.getYard() == null) {

	            throw new OperationFailedException(
	                    "Container is not assigned to any Yard."
	            );

	        }

	        String yardId =
	                container.getYard()
	                        .getFacilityId();

	        Yard yard =
	                yardDAO.getYardById(
	                        yardId
	                );

	        if (yard == null) {

	            throw new OperationFailedException(
	                    "Assigned Yard not found."
	            );

	        }

	        /*
	         * ============================
	         * REMOVE CONTAINER
	         * ============================
	         */

	        int rows =
	                yardDAO.removeContainerFromYard(
	                        yardId,
	                        containerId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Remove Container from Yard."
	            );

	        }

	        /*
	         * ============================
	         * RECALCULATE CAPACITY
	         * ============================
	         */

	        double usedCapacity =
	                yardDAO.getUsedCapacity(
	                        yardId
	                );

	        double remainingCapacity =
	                yard.getYardTotalCapacity()
	                        - usedCapacity;

	        /*
	         * ============================
	         * UPDATE YARD STATUS
	         * ============================
	         */

	        if (yard.getYardStatus()
	                == YardStatus.FULL &&
	                remainingCapacity > 0) {

	            yard.setYardStatus(
	                    YardStatus.AVAILABLE
	            );

	            int yardRows =
	                    yardDAO.updateYard(
	                            yard
	                    );

	            if (yardRows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Update Yard Status."
	                );

	            }

	        }

	        session.commit();

	        System.out.println(
	                "\nContainer Removed from Yard Successfully."
	        );

	        System.out.println(
	                "Container ID : "
	                        + containerId
	        );

	        System.out.println(
	                "Yard ID      : "
	                        + yardId
	        );

	        System.out.printf(
	                "Remaining Capacity : %.2f%n",
	                remainingCapacity
	        );

	    } catch (InvalidDataException |
	             ContainerNotFoundException |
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

}
