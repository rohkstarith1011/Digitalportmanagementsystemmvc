package com.crimsonlogic.service.management;

import com.crimsonlogic.dao.CargoDAO;

import com.crimsonlogic.dao.ContainerDAO;
import com.crimsonlogic.dao.VesselDAO;
import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.exception.CargoNotFoundException;
import com.crimsonlogic.exception.ContainerNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.VesselNotFoundException;
import com.crimsonlogic.exception.YardNotFoundException;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.enums.CargoStatus;
import com.crimsonlogic.model.enums.CargoType;
import com.crimsonlogic.model.enums.ContainerSize;
import com.crimsonlogic.model.enums.ContainerStatus;
import com.crimsonlogic.model.enums.ContainerType;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.enums.VesselStatus;
import com.crimsonlogic.model.enums.VesselType;
import com.crimsonlogic.model.enums.YardStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;
import com.crimsonlogic.dao.NotificationDAO;
import com.crimsonlogic.model.compositionclasses.administration.Notification;
import com.crimsonlogic.model.enums.NotificationStatus;
import com.crimsonlogic.model.enums.NotificationType;

import java.time.LocalDateTime;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;

public class ContainerManagement implements Manageable {
	private static final CargoType FOOD = null;
	private static final CargoType CHEMICALS = null;
	private static final CargoType ELECTRONICS = null;
	private static final CargoType MACHINERY = null;
	private static final CargoType GENERAL = null;
	private Scanner scanner = new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        System.out.println("\n========== ADD CONTAINER ==========\n");

	        System.out.print("Enter Container Name : ");

	        String containerName =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateContainerName(containerName)) {

	            throw new InvalidDataException(
	                    "Invalid Container Name."
	            );

	        }

	        System.out.println(
	                "\n========== AVAILABLE CONTAINER TYPES ==========\n"
	        );

	        for (ContainerType type : ContainerType.values()) {

	            System.out.println(type);

	        }

	        System.out.print("\nEnter Container Type : ");

	        ContainerType containerType;

	        try {

	            containerType =
	                    ContainerType.valueOf(
	                            scanner.nextLine()
	                                    .trim()
	                                    .toUpperCase()
	                    );

	        } catch (IllegalArgumentException exception) {

	            throw new InvalidDataException(
	                    "Invalid Container Type."
	            );

	        }

	        System.out.println(
	                "\n========== AVAILABLE CONTAINER SIZES ==========\n"
	        );

	        for (ContainerSize size : ContainerSize.values()) {

	            System.out.printf(
	                    "%-10s %.2f kg%n",
	                    size,
	                    size.getMaxCapacity()
	            );

	        }

	        System.out.print("\nEnter Container Size : ");

	        ContainerSize containerSize;

	        try {

	            containerSize =
	                    ContainerSize.valueOf(
	                            scanner.nextLine()
	                                    .trim()
	                                    .toUpperCase()
	                    );

	        } catch (IllegalArgumentException exception) {

	            throw new InvalidDataException(
	                    "Invalid Container Size."
	            );

	        }

	        Container container = new Container();

	        container.setAssetId(
	                IdGenerator.generateContainerId()
	        );

	        container.setAssetName(
	                containerName
	        );

	        container.setContainerType(
	                containerType
	        );

	        // Automatically sets maxCapacity
	        container.setContainerSize(
	                containerSize
	        );

	        container.setCurrentCapacity(
	                0
	        );

	        container.setContainerStatus(
	                ContainerStatus.AVAILABLE
	        );

	        container.setVessel(
	                null
	        );

	        container.setYard(
	                null
	        );

	        int rows =
	                containerDAO.addContainer(
	                        container
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Add Container."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nContainer Added Successfully."
	        );

	    } catch (InvalidDataException |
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

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(containerId);

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        while (true) {

	            System.out.println(
	                    "\n========== UPDATE CONTAINER =========="
	            );

	            System.out.println("NAME");
	            System.out.println("TYPE");
	            System.out.println("SIZE");
	            System.out.println("SAVE");
	            System.out.println("CANCEL");

	            System.out.print("\nEnter Operation : ");

	            String operation =
	                    scanner.nextLine().trim().toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    try {

	                        System.out.print("Enter New Container Name : ");

	                        String name =
	                                scanner.nextLine().trim().toUpperCase();

	                        if (!ValidationClass.validateContainerName(name)) {

	                            throw new InvalidDataException(
	                                    "Invalid Container Name."
	                            );

	                        }

	                        container.setAssetName(name);

	                        System.out.println(
	                                "Container Name Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "TYPE":

	                    try {

	                        System.out.println(
	                                "\n========== AVAILABLE CONTAINER TYPES ==========\n"
	                        );

	                        for (ContainerType type : ContainerType.values()) {

	                            System.out.println(type);

	                        }

	                        System.out.print("\nEnter Container Type : ");

	                        ContainerType type =
	                                ContainerType.valueOf(
	                                        scanner.nextLine()
	                                                .trim()
	                                                .toUpperCase()
	                                );

	                        container.setContainerType(type);

	                        System.out.println(
	                                "Container Type Updated Successfully."
	                        );

	                    } catch (IllegalArgumentException exception) {

	                        System.out.println(
	                                "Invalid Container Type."
	                        );

	                    }

	                    break;

	                case "SIZE":

	                    try {

	                        System.out.println(
	                                "\n========== AVAILABLE CONTAINER SIZES ==========\n"
	                        );

	                        for (ContainerSize size : ContainerSize.values()) {

	                            System.out.printf(
	                                    "%-10s %.2f kg%n",
	                                    size,
	                                    size.getMaxCapacity()
	                            );

	                        }

	                        System.out.print("\nEnter Container Size : ");

	                        ContainerSize size =
	                                ContainerSize.valueOf(
	                                        scanner.nextLine()
	                                                .trim()
	                                                .toUpperCase()
	                                );

	                        /*
	                         * Automatically updates maxCapacity
	                         */
	                        container.setContainerSize(size);

	                        /*
	                         * Business Rule:
	                         * Current Capacity cannot exceed
	                         * new Maximum Capacity.
	                         */

	                        if (container.getCurrentCapacity() >
	                                container.getMaxCapacity()) {

	                            throw new InvalidDataException(
	                                    "Current Cargo exceeds the selected Container Size."
	                            );

	                        }

	                        System.out.println(
	                                "Container Size Updated Successfully."
	                        );

	                    } catch (IllegalArgumentException exception) {

	                        System.out.println(
	                                "Invalid Container Size."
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
	                                containerDAO.updateContainer(container);

	                        if (rows <= 0) {

	                            throw new OperationFailedException(
	                                    "Unable to Update Container."
	                            );

	                        }

	                        session.commit();

	                        System.out.println(
	                                "\nContainer Updated Successfully."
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
	             ContainerNotFoundException exception) {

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

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(containerId);

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.MAINTENANCE) {

	            throw new OperationFailedException(
	                    "Container is already under maintenance."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.INTRANSIT) {

	            throw new OperationFailedException(
	                    "Container is currently in transit and cannot be sent for maintenance."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.LOADED) {

	            throw new OperationFailedException(
	                    "Loaded Container cannot be sent for maintenance."
	            );

	        }

	        int rows =
	                containerDAO.deleteContainer(containerId);

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Update Container Status."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nContainer Sent for Maintenance Successfully."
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

	@Override
	public void viewEntityById() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(containerId);

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        System.out.println(
	                "\n========== CONTAINER DETAILS ==========\n"
	        );

	        System.out.printf("%-25s : %s%n",
	                "Container ID",
	                container.getAssetId());

	        System.out.printf("%-25s : %s%n",
	                "Container Name",
	                container.getAssetName());

	        System.out.printf("%-25s : %s%n",
	                "Container Type",
	                container.getContainerType());

	        System.out.printf("%-25s : %s%n",
	                "Container Size",
	                container.getContainerSize());

	        System.out.printf("%-25s : %.2f kg%n",
	                "Maximum Capacity",
	                container.getMaxCapacity());

	        System.out.printf("%-25s : %.2f kg%n",
	                "Current Capacity",
	                container.getCurrentCapacity());

	        System.out.printf("%-25s : %.2f kg%n",
	                "Remaining Capacity",
	                container.getMaxCapacity()
	                        - container.getCurrentCapacity());

	        System.out.printf("%-25s : %s%n",
	                "Container Status",
	                container.getContainerStatus());

	        System.out.printf("%-25s : %s%n",
	                "Assigned Yard",
	                container.getYard() != null
	                        ? container.getYard().getFacilityName()
	                        : "Not Assigned");

	        System.out.printf("%-25s : %s%n",
	                "Assigned Vessel",
	                container.getVessel() != null
	                        ? container.getVessel().getAssetName()
	                        : "Not Assigned");

	        System.out.printf("%-25s : %d%n",
	                "Cargo Count",
	                container.getCargos() != null
	                        ? container.getCargos().size()
	                        : 0);

	    } catch (InvalidDataException |
	             ContainerNotFoundException exception) {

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

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        List<Container> containers =
	                containerDAO.getAllContainers();

	        if (containers == null || containers.isEmpty()) {

	            System.out.println(
	                    "\nNo Containers Found."
	            );

	            return;

	        }

	        System.out.println(
	                "\n========================================== CONTAINERS ==========================================\n"
	        );

	        System.out.printf(
	                "%-10s %-20s %-10s %-10s %-12s %-12s %-15s %-20s %-20s %-10s%n",
	                "ID",
	                "NAME",
	                "TYPE",
	                "SIZE",
	                "MAX CAP",
	                "CUR CAP",
	                "STATUS",
	                "YARD",
	                "VESSEL",
	                "CARGO"
	        );

	        System.out.println(
	                "-------------------------------------------------------------------------------------------------------------------------------"
	        );

	        for (Container container : containers) {

	            System.out.printf(
	                    "%-10s %-20s %-10s %-10s %-12.2f %-12.2f %-15s %-20s %-20s %-10d%n",

	                    container.getAssetId(),

	                    container.getAssetName(),

	                    container.getContainerType(),

	                    container.getContainerSize(),

	                    container.getMaxCapacity(),

	                    container.getCurrentCapacity(),

	                    container.getContainerStatus(),

	                    container.getYard() != null
	                            ? container.getYard().getFacilityName()
	                            : "Not Assigned",

	                    container.getVessel() != null
	                            ? container.getVessel().getAssetName()
	                            : "Not Assigned",

	                    container.getCargos() != null
	                            ? container.getCargos().size()
	                            : 0
	            );

	        }

	    } finally {

	        if (session != null) {

	            session.close();

	        }

	    }

	}
	public void assignCargo() {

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

	        CargoDAO cargoDAO =
	                session.getMapper(
	                        CargoDAO.class
	                );
	        
	        NotificationDAO notificationDAO =
	                session.getMapper(
	                        NotificationDAO.class
	                );

	        System.out.println(
	                "\n========== ASSIGN CARGO TO CONTAINER ==========\n"
	        );

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(containerId);

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.MAINTENANCE) {

	            throw new OperationFailedException(
	                    "Container is under Maintenance."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.INTRANSIT) {

	            throw new OperationFailedException(
	                    "Container is already in Transit."
	            );

	        }

	        /*
	         * ============================
	         * CARGO VALIDATION
	         * ============================
	         */

	        System.out.print("\nEnter Cargo ID : ");

	        String cargoId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateCargoId(cargoId)) {

	            throw new InvalidDataException(
	                    "Invalid Cargo ID."
	            );

	        }

	        Cargo cargo =
	                cargoDAO.getCargoById(cargoId);

	        if (cargo == null) {

	            throw new CargoNotFoundException(
	                    "Cargo not found."
	            );

	        }

	        /*
	         * Already assigned?
	         */

	        if (cargo.getContainer() != null) {

	            throw new OperationFailedException(
	                    "Cargo is already assigned to another Container."
	            );

	        }

	        /*
	         * Shipment Assigned?
	         */

	        if (cargo.getShipment() == null) {

	            throw new OperationFailedException(
	                    "Cargo is not assigned to any Shipment."
	            );

	        }
	        /*
	         * ============================
	         * SHIPMENT VALIDATION
	         * ============================
	         */

	        if (cargo.getShipment().getShipmentStatus()
	                != ShipmentStatus.CUSTOMSCLEARED) {

	            throw new OperationFailedException(
	                    "Shipment has not been Customs Cleared."
	            );

	        }

	        /*
	         * ============================
	         * CONTAINER TYPE VALIDATION
	         * ============================
	         */

	        if (!isContainerCompatible(
	                cargo.getCargoType(),
	                container.getContainerType())) {

	            throw new OperationFailedException(
	                    "Selected Container Type is incompatible with the Cargo Type."
	            );

	        }

	        /*
	         * ============================
	         * CAPACITY VALIDATION
	         * ============================
	         */

	        double newCapacity =
	                container.getCurrentCapacity()
	                        + cargo.getCargoWeight();

	        if (newCapacity >
	                container.getMaxCapacity()) {

	            throw new OperationFailedException(
	                    "Container Capacity Exceeded."
	            );

	        }
	        /*
	         * ============================
	         * ASSIGN CONTAINER TO CARGO
	         * ============================
	         */

	        cargo.setContainer(container);

	        cargo.setCargoStatus(
	                CargoStatus.LOADED
	        );

	        int cargoRows =
	                cargoDAO.assignContainerToCargo(
	                        cargo
	                );

	        if (cargoRows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Cargo to Container."
	            );

	        }

	        /*
	         * ============================
	         * UPDATE CONTAINER
	         * ============================
	         */

	        container.setCurrentCapacity(
	                newCapacity
	        );

	        container.setContainerStatus(
	                ContainerStatus.LOADED
	        );

	        int containerRows =
	                containerDAO.loadContainer(
	                        container
	                );

	        if (containerRows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Update Container."
	            );

	        }
	        
	        /*
	         * =========================================
	         * CONTAINER LOADING NOTIFICATION
	         * =========================================
	         */

	        Notification notification =
	                new Notification();

	        notification.setNotificationId(
	                IdGenerator.generateNotificationId()
	        );

	        notification.setNotificationType(
	                NotificationType.SHIPMENT
	        );

	        notification.setNotificationStatus(
	                NotificationStatus.UNREAD
	        );

	        notification.setMessage(
	                "Your cargo "
	                        + cargo.getCargoId()
	                        + " has been loaded into container "
	                        + container.getAssetId()
	                        + "."
	        );

	        notification.setNotificationDateTime(
	                LocalDateTime.now()
	        );

	        notification.setShipment(
	                cargo.getShipment()
	        );

	        int notificationRows =
	                notificationDAO.addNotification(
	                        notification
	                );

	        if (notificationRows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Create Container Loading Notification."
	            );
	        }

	        session.commit();

	        System.out.println(
	                "\nCargo Assigned Successfully."
	        );

	    } catch (InvalidDataException |
	             ContainerNotFoundException |
	             CargoNotFoundException |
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
	private boolean isContainerCompatible(
	        CargoType cargoType,
	        ContainerType containerType) {

	    switch (cargoType) {

	        case FOOD:

	            return containerType ==
	                    ContainerType.REEFER;

	        case CHEMICALS:

	            return containerType ==
	                    ContainerType.HAZARDOUS;

	        case ELECTRONICS:
	        case MACHINERY:
	        case GENERAL:
	        case TEXTILES:
	        case AUTOMOBILE:

	            return containerType ==
	                    ContainerType.DRY;

	        default:

	            return false;

	    }

	}


	public void removeCargo() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil
	                .getSqlSessionFactory()
	                .openSession();

	        CargoDAO cargoDAO =
	                session.getMapper(
	                        CargoDAO.class
	                );

	        ContainerDAO containerDAO =
	                session.getMapper(
	                        ContainerDAO.class
	                );

	        System.out.println(
	                "\n========== REMOVE CARGO FROM CONTAINER ==========\n"
	        );

	        /*
	         * ============================
	         * CARGO VALIDATION
	         * ============================
	         */

	        System.out.print("Enter Cargo ID : ");

	        String cargoId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateCargoId(cargoId)) {

	            throw new InvalidDataException(
	                    "Invalid Cargo ID."
	            );

	        }

	        Cargo cargo =
	                cargoDAO.getCargoById(cargoId);

	        if (cargo == null) {

	            throw new CargoNotFoundException(
	                    "Cargo not found."
	            );

	        }

	        if (cargo.getContainer() == null) {

	            throw new OperationFailedException(
	                    "Cargo is not assigned to any Container."
	            );

	        }

	        if (cargo.getCargoStatus()
	                != CargoStatus.LOADED) {

	            throw new OperationFailedException(
	                    "Only Loaded Cargo can be removed."
	            );

	        }

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        Container container =
	                containerDAO.getContainerById(
	                        cargo.getContainer().getAssetId()
	                );

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Assigned Container not found."
	            );

	        }

	        /*
	         * ============================
	         * CAPACITY VALIDATION
	         * ============================
	         */

	        double newCapacity =
	                container.getCurrentCapacity()
	                        - cargo.getCargoWeight();

	        if (newCapacity < 0) {

	            throw new OperationFailedException(
	                    "Container Capacity became invalid."
	            );

	        }

	        /*
	         * ============================
	         * REMOVE CARGO
	         * ============================
	         */

	        cargo.setContainer(
	                null
	        );

	        cargo.setCargoStatus(
	                CargoStatus.PENDING
	        );

	        int cargoRows =
	                cargoDAO.assignContainerToCargo(
	                        cargo
	                );

	        if (cargoRows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Remove Cargo from Container."
	            );

	        }

	        /*
	         * ============================
	         * UPDATE CONTAINER
	         * ============================
	         */

	        container.setCurrentCapacity(
	                newCapacity
	        );

	        if (newCapacity == 0) {

	            container.setContainerStatus(
	                    ContainerStatus.AVAILABLE
	            );

	        } else {

	            container.setContainerStatus(
	                    ContainerStatus.LOADED
	            );

	        }

	        int containerRows =
	                containerDAO.loadContainer(
	                        container
	                );

	        if (containerRows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Update Container."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nCargo Removed Successfully."
	        );

	    } catch (InvalidDataException |
	             CargoNotFoundException |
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
	
	public void assignYard() {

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
	                "\n========== ASSIGN YARD TO CONTAINER ==========\n"
	        );

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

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

	        if (container.getContainerStatus()
	                == ContainerStatus.INTRANSIT) {

	            throw new OperationFailedException(
	                    "Container is already in Transit."
	            );

	        }

	        /*
	         * ============================
	         * DISPLAY AVAILABLE YARDS
	         * ============================
	         */

	        List<Yard> yards =
	                yardDAO.getAllYards();

	        System.out.println(
	                "\n========== AVAILABLE YARDS ==========\n"
	        );

	        System.out.printf(
	                "%-10s %-25s %-15s %-15s%n",
	                "ID",
	                "NAME",
	                "TYPE",
	                "STATUS"
	        );

	        System.out.println(
	                "-----------------------------------------------------------------------"
	        );

	        for (Yard yard : yards) {

	            System.out.printf(
	                    "%-10s %-25s %-15s %-15s%n",
	                    yard.getFacilityId(),
	                    yard.getFacilityName(),
	                    yard.getYardType(),
	                    yard.getYardStatus()
	            );

	        }

	        /*
	         * ============================
	         * YARD VALIDATION
	         * ============================
	         */

	        System.out.print(
	                "\nEnter Yard ID : "
	        );

	        String yardId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateYardId(yardId)) {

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
	                == YardStatus.FULL) {

	            throw new OperationFailedException(
	                    "Selected Yard is Full."
	            );

	        }

	        if (yard.getYardStatus()
	                == YardStatus.MAINTENANCE) {

	            throw new OperationFailedException(
	                    "Selected Yard is under Maintenance."
	            );

	        }

	        /*
	         * Already assigned?
	         */

	        if (container.getYard() != null &&
	            container.getYard()
	                    .getFacilityId()
	                    .equals(
	                            yard.getFacilityId()
	                    )) {

	            throw new OperationFailedException(
	                    "Container is already assigned to the selected Yard."
	            );

	        }

	        /*
	         * ============================
	         * ASSIGN YARD
	         * ============================
	         */

	        int rows =
	                containerDAO.assignYard(
	                        containerId,
	                        yardId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Yard."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nYard Assigned Successfully."
	        );

	    } catch (InvalidDataException |
	             ContainerNotFoundException |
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
	public void assignVessel() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil
	                .getSqlSessionFactory()
	                .openSession();

	        ContainerDAO containerDAO =
	                session.getMapper(ContainerDAO.class);

	        VesselDAO vesselDAO =
	                session.getMapper(VesselDAO.class);
	        
	        NotificationDAO notificationDAO =
	                session.getMapper(NotificationDAO.class);

	        System.out.println(
	                "\n========== ASSIGN VESSEL ==========\n"
	        );

	        /*
	         * ============================
	         * CONTAINER VALIDATION
	         * ============================
	         */

	        System.out.print("Enter Container ID : ");

	        String containerId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateContainerId(containerId)) {

	            throw new InvalidDataException(
	                    "Invalid Container ID."
	            );

	        }

	        Container container =
	                containerDAO.getContainerById(containerId);

	        if (container == null) {

	            throw new ContainerNotFoundException(
	                    "Container not found."
	            );

	        }

	        if (container.getContainerStatus()
	                == ContainerStatus.INTRANSIT) {

	            throw new OperationFailedException(
	                    "Container is already in Transit."
	            );

	        }

	        if (container.getYard() == null) {

	            throw new OperationFailedException(
	                    "Container is not assigned to any Yard."
	            );

	        }

	        if (container.getCurrentCapacity() <= 0) {

	            throw new OperationFailedException(
	                    "Cannot assign an Empty Container to a Vessel."
	            );

	        }

	        /*
	         * ============================
	         * DISPLAY VESSELS
	         * ============================
	         */

	        List<Vessel> vesselList =
	                vesselDAO.getAllVessels();

	        System.out.println(
	                "\n========== AVAILABLE VESSELS ==========\n"
	        );

	        System.out.printf(
	                "%-10s %-20s %-15s %-15s %-20s%n",
	                "ID",
	                "NAME",
	                "CAPACITY",
	                "STATUS",
	                "TYPE"
	        );

	        System.out.println(
	                "----------------------------------------------------------------------------"
	        );

	        for (Vessel vessel : vesselList) {

	            System.out.printf(
	                    "%-10s %-20s %-15.2f %-15s %-20s%n",
	                    vessel.getAssetId(),
	                    vessel.getAssetName(),
	                    vessel.getVesselCapacity(),
	                    vessel.getVesselStatus(),
	                    vessel.getVesselType()
	            );

	        }

	        /*
	         * ============================
	         * VESSEL VALIDATION
	         * ============================
	         */

	        System.out.print(
	                "\nEnter Vessel ID : "
	        );

	        String vesselId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateVesselId(vesselId)) {

	            throw new InvalidDataException(
	                    "Invalid Vessel ID."
	            );

	        }

	        Vessel vessel =
	                vesselDAO.getVesselById(vesselId);

	        if (vessel == null) {

	            throw new VesselNotFoundException(
	                    "Vessel not found."
	            );

	        }

	        if (vessel.getVesselStatus()
	                != VesselStatus.DOCKED) {

	            throw new OperationFailedException(
	                    "Selected Vessel is not Docked."
	            );

	        }

	        if (vessel.getVesselType()
	                != VesselType.CONTAINERSHIP) {

	            throw new OperationFailedException(
	                    "Selected Vessel cannot transport Containers."
	            );

	        }

	        if (container.getVessel() != null &&
	                container.getVessel()
	                        .getAssetId()
	                        .equals(vesselId)) {

	            throw new OperationFailedException(
	                    "Container is already assigned to this Vessel."
	            );

	        }

	        /*
	         * ============================
	         * ASSIGN VESSEL
	         * ============================
	         */

	        int rows =
	                containerDAO.assignVessel(
	                        containerId,
	                        vesselId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Vessel."
	            );

	        }
	        
	        

	        /*
	         * ============================
	         * UPDATE VESSEL STATUS
	         * ============================
	         */

	        vessel.setVesselStatus(
	                VesselStatus.INTRANSIT
	        );

	        rows =
	                vesselDAO.updateVessel(
	                        vessel
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Update Vessel."
	            );
	        }


	        /*
	         * =========================================
	         * DELIVERY NOTIFICATIONS
	         * =========================================
	         */

	        for (Cargo cargo : container.getCargos()) {

	            if (cargo.getShipment() == null) {
	                continue;
	            }

	            Notification notification =
	                    new Notification();

	            notification.setNotificationId(
	                    IdGenerator.generateNotificationId()
	            );

	            notification.setNotificationType(
	                    NotificationType.DELIVERY
	            );

	            notification.setNotificationStatus(
	                    NotificationStatus.UNREAD
	            );

	            notification.setMessage(
	                    "Your cargo "
	                            + cargo.getCargoId()
	                            + " has been loaded onto vessel "
	                            + vessel.getAssetId()
	                            + " and is now in transit."
	            );

	            notification.setNotificationDateTime(
	                    LocalDateTime.now()
	            );

	            notification.setShipment(
	                    cargo.getShipment()
	            );

	            int notificationRows =
	                    notificationDAO.addNotification(
	                            notification
	                    );

	            if (notificationRows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Create Delivery Notification."
	                );
	            }
	        }

	        session.commit();
	        

	        System.out.println(
	                "\nContainer Assigned to Vessel Successfully."
	        );

	    } catch (InvalidDataException |
	             ContainerNotFoundException |
	             VesselNotFoundException |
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
//    private static ConcurrentHashMap<String, Container> containerMap =
//            new ConcurrentHashMap<>();
//    Scanner scanner=new Scanner(System.in);
//    ValidationClass regex=new ValidationClass();
//    @Override
//    public void add() {
//
//        try {
//
//            System.out.print(
//                    "Enter Container Id : "
//            );
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            if (containerMap.containsKey(containerId)) {
//
//                System.out.println(
//                        "Container Already Exists"
//                );
//
//                return;
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter Container Name : "
//            );
//
//            String containerName =
//                    scanner.nextLine().toUpperCase();
//
//            System.out.print(
//                    "Enter Container Type : "
//            );
//
//            String containerType =
//                    scanner.nextLine().toUpperCase();
//
//            System.out.print(
//                    "Enter Container Capacity : "
//            );
//
//            double containerCapacity =
//                    scanner.nextDouble();
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter Container Status : "
//            );
//
//            String containerStatus =
//                    scanner.nextLine().toUpperCase();
//
//            Container container =
//                    new Container();
//
//            container.setAssetId(
//                    containerId
//            );
//
//            container.setAssetName(
//                    containerName
//            );
//
//            container.setContainerType(
//                    containerType
//            );
//
//            container.setMaxCapacity(
//                    containerCapacity
//            );
//
//            container.setAssetStatus(
//                    containerStatus
//            );
//
//            containerMap.put(
//                    containerId,
//                    container
//            );
//
//            System.out.println(
//                    "Container Added Successfully"
//            );
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//
//    @Override
//    public void update() {
//
//        int choice;
//
//        System.out.println(
//                "\n===== UPDATE CONTAINER ====="
//        );
//
//        System.out.println(
//                "1. Update Container Type"
//        );
//
//        System.out.println(
//                "2. Update Container Capacity"
//        );
//
//        System.out.println(
//                "3. Update Container Status"
//        );
//
//        System.out.print(
//                "Enter Choice : "
//        );
//
//        choice = scanner.nextInt();
//
//        switch (choice) {
//
//            case 1:
//                updateContainerType();
//                break;
//
//            case 2:
//                updateContainerCapacity();
//                break;
//
//            case 3:
//                updateContainerStatus();
//                break;
//
//            default:
//                System.out.println(
//                        "Invalid Choice"
//                );
//        }
//    }
//    private void updateContainerStatus() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//
//                return;
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter New Status : "
//            );
//
//            String status =
//                    scanner.nextLine().toUpperCase();
//
//            container.setAssetStatus(
//                    status
//            );
//
//            System.out.println(
//                    "Container Status Updated Successfully"
//            );
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    private void updateContainerCapacity() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//
//                return;
//            }
//
//            System.out.print(
//                    "Enter New Capacity : "
//            );
//
//            double capacity =
//                    scanner.nextDouble();
//
//            container.setMaxCapacity(
//                    capacity
//            );
//
//            System.out.println(
//                    "Container Capacity Updated Successfully"
//            );
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    private void updateContainerType() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//
//                return;
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter New Container Type : "
//            );
//
//            String containerType =
//                    scanner.nextLine().toUpperCase();
//
//            container.setContainerType(
//                    containerType
//            );
//
//            System.out.println(
//                    "Container Type Updated Successfully"
//            );
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void viewAvailableContainers(){
//
//        containerMap.values()
//                .stream().filter(container -> container.getAssetStatus().
//                        equalsIgnoreCase("available"))
//                .forEach(System.out::println);
//    }
//    @Override
//    public void delete() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.remove(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//            }
//            else {
//
//                System.out.println(
//                        "Container Deleted Successfully"
//                );
//            }
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//
//    @Override
//    public void findById() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//            }
//            else {
//
//                System.out.println(
//                        container
//                );
//            }
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void assignContainerToYard() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//
//                return;
//            }
//
//            System.out.print(
//                    "Enter Yard Id : "
//            );
//
//            String yardId =
//                    scanner.next();
//
//            if (!regex.validateYardId(yardId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Yard Id. Format : YAR001"
//                );
//            }
//            containerMap.put(yardId,container);
//            System.out.println(
//                    "Container Assigned To Yard Successfully"
//            );
//
//        }
//        catch (InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void removeContainerFromYard() {
//
//        System.out.print(
//                "Enter Container Id : "
//        );
//
//        try {
//
//            String containerId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateContainerId(containerId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Container Id. Format : CON001"
//                );
//            }
//
//            Container container =
//                    containerMap.get(containerId);
//
//            if (container == null) {
//
//                System.out.println(
//                        "Container Not Found"
//                );
//
//                return;
//            }
//
//            container.setAssetStatus(
//                    "AVAILABLE"
//            );
//
//            System.out.println(
//                    "Container Removed From Yard Successfully"
//            );
//
//        }
//        catch (InvalidDataException ex) {
//
//            System.out.println(
//                    ex.getMessage()
//            );
//        }
//    }
//
//    public void searchContainerByType() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Container Type : "
//        );
//
//        String containerType =
//                scanner.nextLine();
//
//        List<Container> containers =
//                containerMap.values()
//                        .stream()
//                        .filter(
//                                container ->
//                                        container.getContainerType()
//                                                .equalsIgnoreCase(
//                                                        containerType
//                                                )
//                        )
//                        .toList();
//
//        if(containers.isEmpty()) {
//
//            System.out.println(
//                    "No Containers Found"
//            );
//
//            return;
//        }
//
//        containers.forEach(
//                System.out::println
//        );
//    }
//    public void containerAnalytics() {
//
//        int choice;
//
//        while (true) {
//
//            System.out.println(
//                    "\n===== CONTAINER ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Count Containers By Type"
//            );
//
//            System.out.println(
//                    "2. List Available Containers"
//            );
//
//            System.out.println(
//                    "3. List Occupied Containers"
//            );
//
//            System.out.println(
//                    "4. Container Capacity Statistics"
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
//                            "\nCount Containers By Type"
//                    );
//
//                    containerMap.values()
//                            .stream()
//                            .collect(
//                                    Collectors.groupingBy(
//                                            Container::getContainerType,
//                                            Collectors.counting()
//                                    )
//                            )
//                            .forEach(
//                                    (type, count) ->
//                                            System.out.println(
//                                                    type + " : " + count
//                                            )
//                            );
//
//                    break;
//
//                case 2:
//
//                    System.out.println(
//                            "\nAvailable Containers"
//                    );
//
//                    containerMap.values()
//                            .stream()
//                            .filter(
//                                    container ->
//                                            container.getAssetStatus()
//                                                    .equalsIgnoreCase(
//                                                            "AVAILABLE"
//                                                    )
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
//                            "\nOccupied Containers"
//                    );
//
//                    containerMap.values()
//                            .stream()
//                            .filter(
//                                    container ->
//                                            container.getAssetStatus()
//                                                    .equalsIgnoreCase(
//                                                            "OCCUPIED"
//                                                    )
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 4:
//
//                    System.out.println(
//                            "\nContainer Capacity Statistics"
//                    );
//
//                    DoubleSummaryStatistics statistics =
//                            containerMap.values()
//                                    .stream()
//                                    .mapToDouble(
//                                            Container::getMaxCapacity
//                                    )
//                                    .summaryStatistics();
//
//                    System.out.println(
//                            "Count : "
//                                    + statistics.getCount()
//                    );
//
//                    System.out.println(
//                            "Average : "
//                                    + statistics.getAverage()
//                    );
//
//                    System.out.println(
//                            "Maximum : "
//                                    + statistics.getMax()
//                    );
//
//                    System.out.println(
//                            "Minimum : "
//                                    + statistics.getMin()
//                    );
//
//                    System.out.println(
//                            "Sum : "
//                                    + statistics.getSum()
//                    );
//
//                    break;
//
//                case 0:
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
////        Count containers by type
////
////        Available containers
////
////        Occupied containers
////
////        Container utilization
////
////        Container capacity statistics
//    }
//
//
