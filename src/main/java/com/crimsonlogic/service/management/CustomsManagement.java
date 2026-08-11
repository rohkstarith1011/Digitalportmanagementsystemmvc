package com.crimsonlogic.service.management;

import com.crimsonlogic.dao.CustomsDAO;

import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.exception.ClearanceNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.ShipmentNotFoundException;
import com.crimsonlogic.model.compositionclasses.administration.CustomsClearance;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.ClearanceStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import com.crimsonlogic.model.enums.NotificationType;

import org.apache.ibatis.session.SqlSession;

 public class CustomsManagement implements Manageable {
	 private final Scanner scanner = new Scanner(System.in);

	    private CustomsOfficer customsOfficer;

	    public CustomsManagement(CustomsOfficer customsOfficer) {

	        this.customsOfficer = customsOfficer;

	    }
	    @Override
	    public void createEntity() {

	        SqlSession session = null;

	        try {

	            session = MyBatisUtil.getSqlSessionFactory().openSession();

	            CustomsDAO customsDAO =
	                    session.getMapper(CustomsDAO.class);

	            ShipmentDAO shipmentDAO =
	                    session.getMapper(ShipmentDAO.class);

	            System.out.print("Enter Shipment ID : ");

	            String shipmentId =
	                    scanner.nextLine().trim().toUpperCase();

	            if (!ValidationClass.validateShipmentId(shipmentId)) {

	                throw new InvalidDataException(
	                        "Invalid Shipment ID."
	                );

	            }

	            Shipment shipment =
	                    shipmentDAO.getShipmentById(shipmentId);

	            if (shipment == null) {

	                throw new ShipmentNotFoundException(
	                        "Shipment not found."
	                );

	            }

	            if (shipment.getShipmentStatus()
	                    != ShipmentStatus.CUSTOMSPENDING) {

	                throw new OperationFailedException(
	                        "Only Shipments with CUSTOMSPENDING status can be inspected."
	                );

	            }

	            CustomsClearance existingClearance =
	                    customsDAO.getClearanceByShipment(shipmentId);

	            if (existingClearance != null) {

	                throw new OperationFailedException(
	                        "Customs Clearance already exists for this Shipment."
	                );

	            }

	            CustomsClearance clearance =
	                    new CustomsClearance();

	            clearance.setClearanceId(
	                    IdGenerator.generateClearanceId()
	            );

	            clearance.setInspectionDateTime(
	                    LocalDateTime.now()
	            );

	            clearance.setClearanceStatus(
	                    ClearanceStatus.PENDING
	            );

	            clearance.setShipment(
	                    shipment
	            );

	            clearance.setCustomsOfficer(
	                    customsOfficer
	            );

	            int rows =
	                    customsDAO.addClearance(
	                            clearance
	                    );

	            if (rows <= 0) {

	                throw new OperationFailedException(
	                        "Unable to Create Customs Clearance."
	                );

	            }

	            session.commit();

	            System.out.println(
	                    "\nCustoms Clearance Created Successfully."
	            );

	            System.out.println(
	                    "Clearance ID : "
	                            + clearance.getClearanceId()
	            );

	        } catch (ShipmentNotFoundException |
	                 InvalidDataException |
	                 OperationFailedException exception) {

	            session.rollback();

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

	            CustomsDAO customsDAO =
	                    session.getMapper(CustomsDAO.class);

	            ShipmentDAO shipmentDAO =
	                    session.getMapper(ShipmentDAO.class);

	            System.out.print("Enter Clearance ID : ");

	            String clearanceId =
	                    scanner.nextLine().trim().toUpperCase();

	            if (!ValidationClass.validateClearanceId(clearanceId)) {

	                throw new InvalidDataException(
	                        "Invalid Clearance ID."
	                );

	            }

	            CustomsClearance clearance =
	                    customsDAO.getClearanceById(clearanceId);

	            if (clearance == null) {

	                throw new ClearanceNotFoundException(
	                        "Customs Clearance not found."
	                );

	            }

	            if (clearance.getClearanceStatus()
	                    != ClearanceStatus.PENDING) {

	                throw new OperationFailedException(
	                        "Only Pending Clearances can be updated."
	                );

	            }

	            Shipment shipment =
	                    clearance.getShipment();

	            while (true) {

	                System.out.println(
	                        "\n========== UPDATE CUSTOMS CLEARANCE =========="
	                );

	                System.out.println("STATUS");
	                System.out.println("SAVE");
	                System.out.println("CANCEL");

	                System.out.print("\nEnter Operation : ");

	                String operation =
	                        scanner.nextLine().trim().toUpperCase();

	                switch (operation) {

	                case "STATUS":

	                    System.out.println("\n1. APPROVED");
	                    System.out.println("2. REJECTED");

	                    try {

	                        System.out.print("Enter Choice : ");

	                        int choice =
	                                Integer.parseInt(
	                                        scanner.nextLine().trim()
	                                );

	                        ClearanceStatus selectedStatus;

	                        ShipmentStatus selectedShipmentStatus;

	                        switch (choice) {

	                            case 1:

	                                selectedStatus =
	                                        ClearanceStatus.APPROVED;

	                                selectedShipmentStatus =
	                                        ShipmentStatus.CUSTOMSCLEARED;

	                                break;

	                            case 2:

	                                selectedStatus =
	                                        ClearanceStatus.REJECTED;

	                                selectedShipmentStatus =
	                                        ShipmentStatus.CUSTOMSREJECTED;

	                                break;

	                            default:

	                                throw new InvalidDataException(
	                                        "Invalid Choice."
	                                );

	                        }

	                        System.out.println(
	                                "\nSelected Status : "
	                                        + selectedStatus
	                        );

	                        System.out.print(
	                                "Proceed with this decision? (YES/NO): "
	                        );

	                        String confirmation =
	                                scanner.nextLine().trim().toUpperCase();

	                        if (!confirmation.equals("YES")) {

	                            System.out.println(
	                                    "Status Update Cancelled."
	                            );

	                            break;

	                        }

	                        clearance.setClearanceStatus(
	                                selectedStatus
	                        );

	                        clearance.setClearanceDateTime(
	                                LocalDateTime.now()
	                        );

	                        shipment.setShipmentStatus(
	                                selectedShipmentStatus
	                        );

	                        System.out.println(
	                                "Clearance Status Updated."
	                        );

	                    } catch (Exception exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                    case "SAVE":

	                        try {

	                            int clearanceRows =
	                                    customsDAO.updateClearance(
	                                            clearance
	                                    );

	                            if (clearanceRows <= 0) {

	                                throw new OperationFailedException(
	                                        "Unable to Update Customs Clearance."
	                                );

	                            }

	                            int shipmentRows =
	                                    shipmentDAO.updateShipment(
	                                            shipment
	                                    );

	                            if (shipmentRows <= 0) {

	                                throw new OperationFailedException(
	                                        "Unable to Update Shipment Status."
	                                );

	                            }
	                            
	                            /*
	                             * =========================================
	                             * CUSTOMS NOTIFICATION
	                             * =========================================
	                             */

	                            NotificationManagement notificationManagement =
	                                    new NotificationManagement();

	                            if (clearance.getClearanceStatus()
	                                    == ClearanceStatus.APPROVED) {

	                                notificationManagement.createNotification(
	                                        shipment,
	                                        NotificationType.CUSTOMS,
	                                        "Your shipment "
	                                                + shipment.getShipmentId()
	                                                + " has been cleared by customs "
	                                                + "and is expected to be loaded into a container.",
	                                        session
	                                );

	                            }
	                            else if (clearance.getClearanceStatus()
	                                    == ClearanceStatus.REJECTED) {

	                                notificationManagement.createNotification(
	                                        shipment,
	                                        NotificationType.CUSTOMS,
	                                        "Your shipment "
	                                                + shipment.getShipmentId()
	                                                + " has been rejected by customs.",
	                                        session
	                                );

	                            }

	                            session.commit();

	                            System.out.println(
	                                    "\nCustoms Clearance Updated Successfully."
	                            );

	                            System.out.println(
	                                    "Shipment Status Updated Successfully."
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

	        } catch (ClearanceNotFoundException |
	                 InvalidDataException |
	                 OperationFailedException exception) {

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

	        System.out.println(
	                "\nCustoms Clearance records cannot be deleted."
	        );

	    }

	    @Override
	    public void viewEntityById() {

	        SqlSession session = null;

	        try {

	            session = MyBatisUtil.getSqlSessionFactory().openSession();

	            CustomsDAO customsDAO =
	                    session.getMapper(CustomsDAO.class);

	            System.out.print("Enter Clearance ID : ");

	            String clearanceId =
	                    scanner.nextLine().trim().toUpperCase();

	            if (!ValidationClass.validateClearanceId(clearanceId)) {

	                throw new InvalidDataException(
	                        "Invalid Clearance ID."
	                );

	            }

	            CustomsClearance clearance =
	                    customsDAO.getClearanceById(clearanceId);

	            if (clearance == null) {

	                throw new ClearanceNotFoundException(
	                        "Customs Clearance not found."
	                );

	            }

	            System.out.println(
	                    "\n========== CUSTOMS CLEARANCE DETAILS =========="
	            );

	            System.out.println(clearance);

	        } catch (Exception exception) {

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

	            CustomsDAO customsDAO =
	                    session.getMapper(CustomsDAO.class);

	            List<CustomsClearance> clearances =
	                    customsDAO.getAllClearances();

	            if (clearances == null ||
	                    clearances.isEmpty()) {

	                System.out.println(
	                        "\nNo Customs Clearances Found."
	                );

	                return;

	            }

	            System.out.println("\n=========================================================================================================================================");
	            System.out.printf("%-10s %-20s %-20s %-12s %-12s %-15s%n",
	                    "ID",
	                    "INSPECTION",
	                    "CLEARANCE",
	                    "STATUS",
	                    "SHIPMENT",
	                    "OFFICER");
	            System.out.println("=========================================================================================================================================");

	            DateTimeFormatter formatter =
	                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

	            for (CustomsClearance clearance : clearances) {

	                System.out.printf(
	                        "%-10s %-20s %-20s %-12s %-12s %-15s%n",

	                        clearance.getClearanceId(),

	                        clearance.getInspectionDateTime() != null
	                                ? clearance.getInspectionDateTime().format(formatter)
	                                : "N/A",

	                        clearance.getClearanceDateTime() != null
	                                ? clearance.getClearanceDateTime().format(formatter)
	                                : "N/A",

	                        clearance.getClearanceStatus(),

	                        clearance.getShipment() != null
	                                ? clearance.getShipment().getShipmentId()
	                                : "N/A",

	                        clearance.getCustomsOfficer() != null
	                                ? clearance.getCustomsOfficer().getUserName()
	                                : "N/A"
	                );

	            }

	            System.out.println("=========================================================================================================================================");

	        } catch (Exception exception) {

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
//    ValidationClass regex = new ValidationClass();
//
//    private static ArrayList<CustomsClearance>
//            customsClearanceList =
//            new ArrayList<>();
//
//    Scanner scanner =
//            new Scanner(System.in);
//
//    @Override
//    public void updateStatus() {
//
//        System.out.print(
//                "Enter Clearance Id : "
//        );
//
//        try {
//
//            String clearanceId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateClearanceId(clearanceId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Clearance Id. Format : CLR001"
//                );
//            }
//
//            CustomsClearance clearance =
//                    customsClearanceList.stream()
//                            .filter(
//                                    currentClearance ->
//                                            currentClearance.getClearanceId()
//                                                    .equalsIgnoreCase(
//                                                            clearanceId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(clearance == null) {
//
//                System.out.println(
//                        "Clearance Not Found"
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
//            clearance.setClearanceStatus(
//                    status
//            );
//
//            System.out.println(
//                    "Status Updated Successfully"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void approveClearance() {
//
//        System.out.print(
//                "Enter Clearance Id : "
//        );
//
//        try {
//
//            String clearanceId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateClearanceId(clearanceId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Clearance Id. Format : CLR001"
//                );
//            }
//
//            CustomsClearance clearance =
//                    customsClearanceList.stream()
//                            .filter(
//                                    currentClearance ->
//                                            currentClearance.getClearanceId()
//                                                    .equalsIgnoreCase(
//                                                            clearanceId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(clearance == null) {
//
//                System.out.println(
//                        "Clearance Not Found"
//                );
//
//                return;
//            }
//
//            clearance.setClearanceStatus(
//                    "APPROVED"
//            );
//
//            System.out.println(
//                    "Customs Clearance Approved"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void rejectClearance() {
//
//        System.out.print(
//                "Enter Clearance Id : "
//        );
//
//        try {
//
//            String clearanceId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateClearanceId(clearanceId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Clearance Id. Format : CLR001"
//                );
//            }
//
//            CustomsClearance clearance =
//                    customsClearanceList.stream()
//                            .filter(
//                                    currentClearance ->
//                                            currentClearance.getClearanceId()
//                                                    .equalsIgnoreCase(
//                                                            clearanceId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(clearance == null) {
//
//                System.out.println(
//                        "Clearance Not Found"
//                );
//
//                return;
//            }
//
//            clearance.setClearanceStatus(
//                    "REJECTED"
//            );
//
//            System.out.println(
//                    "Customs Clearance Rejected"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void findClearanceById() {
//
//        System.out.print(
//                "Enter Clearance Id : "
//        );
//
//        try {
//
//            String clearanceId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateClearanceId(clearanceId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Clearance Id. Format : CLR001"
//                );
//            }
//
//            Optional<CustomsClearance> clearance =
//                    customsClearanceList.stream()
//                            .filter(
//                                    currentClearance ->
//                                            currentClearance.getClearanceId()
//                                                    .equalsIgnoreCase(
//                                                            clearanceId
//                                                    )
//                            )
//                            .findFirst();
//
//            if(clearance.isPresent()) {
//
//                System.out.println(
//                        clearance.get()
//                );
//            }
//            else {
//
//                System.out.println(
//                        "Clearance Not Found"
//                );
//            }
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void viewPendingClearances() {
//
//        customsClearanceList.stream()
//                .filter(
//                        clearance ->
//                                clearance.getClearanceStatus()
//                                        .equalsIgnoreCase(
//                                                "PENDING"
//                                        )
//                )
//                .forEach(
//                        System.out::println
//                );
//    }
//    public void viewApprovedClearances() {
//
//        customsClearanceList.stream()
//                .filter(
//                        clearance ->
//                                clearance.getClearanceStatus()
//                                        .equalsIgnoreCase(
//                                                "APPROVED"
//                                        )
//                )
//                .forEach(
//                        System.out::println
//                );
//    }
//
//    //advance requirement
//    public void validateHazardousCargo() {
//
//        customsClearanceList.stream()
//                .filter(
//                        clearance ->
//                                clearance.getCargo() != null
//                                        &&
//                                        clearance.getCargo()
//                                                .isHazardous()
//                )
//                .forEach(
//                        System.out::println
//                );
//    }
//    public void customsAnalytics() {
//
//        int choice;
//
//        do {
//
//            System.out.println(
//                    "\n===== CUSTOMS ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Approved Clearances"
//            );
//
//            System.out.println(
//                    "2. Pending / Rejected Clearances"
//            );
//
//            System.out.println(
//                    "3. View Partition Summary"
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
//            Map<Boolean, List<CustomsClearance>>
//                    clearancePartition =
//
//                    customsClearanceList.stream()
//                            .collect(
//                                    Collectors.partitioningBy(
//                                            clearance ->
//                                                    clearance
//                                                            .getClearanceStatus()
//                                                            .equalsIgnoreCase(
//                                                                    "APPROVED"
//                                                            )
//                                    )
//                            );
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.println(
//                            "\nApproved Clearances"
//                    );
//
//                    clearancePartition.get(true)
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 2:
//
//                    System.out.println(
//                            "\nPending / Rejected Clearances"
//                    );
//
//                    clearancePartition.get(false)
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 3:
//
//                    System.out.println(
//                            "\nPartition Summary"
//                    );
//
//                    System.out.println(
//                            "Approved : "
//                                    + clearancePartition
//                                    .get(true)
//                                    .size()
//                    );
//
//                    System.out.println(
//                            "Pending / Rejected : "
//                                    + clearancePartition
//                                    .get(false)
//                                    .size()
//                    );
//
//                    break;
//
//                case 0:
//
//                    break;
//
//                default:
//
//                    System.out.println(
//                            "Invalid Choice"
//                    );
//            }
//
//        } while (choice != 0);
//    }
//
//
//}
//
