package com.crimsonlogic.service.management;

import com.crimsonlogic.dao.BerthDAO;
import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.exception.BerthNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.PortNotFoundException;
import com.crimsonlogic.model.enums.BerthStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Berth;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.TreeSet;

import org.apache.ibatis.session.SqlSession;

public class BerthManagement implements Manageable {
	private Scanner scanner  = new Scanner(System.in);
	@Override
	public void createEntity() {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil
	                        .getSqlSessionFactory()
	                        .openSession();

	        BerthDAO berthDAO =
	                session.getMapper(
	                        BerthDAO.class
	                );

	        PortDAO portDAO =
	                session.getMapper(
	                        PortDAO.class
	                );

	        System.out.println(
	                "\n========== ADD BERTH ==========\n"
	        );

	        System.out.print(
	                "Enter Berth Name : "
	        );

	        String berthName =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateBerthName(
	                berthName
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Berth Name."
	            );

	        }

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

	        Berth berth =
	                new Berth();

	        berth.setFacilityId(
	                IdGenerator.generateBerthId()
	        );

	        berth.setFacilityName(
	                berthName
	        );

	        berth.setFacilityLocation(
	                portId
	        );

	        berth.setOccupied(
	                false
	        );

	        berth.setBerthStatus(
	                BerthStatus.AVAILABLE
	        );

	        int rows =
	                berthDAO.addBerth(
	                        berth
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Add Berth."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nBerth Added Successfully."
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

	        BerthDAO berthDAO =
	                session.getMapper(
	                        BerthDAO.class
	                );

	        PortDAO portDAO =
	                session.getMapper(
	                        PortDAO.class
	                );

	        System.out.print(
	                "Enter Berth ID : "
	        );

	        String berthId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateBerthId(
	                berthId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Berth ID."
	            );

	        }

	        Berth berth =
	                berthDAO.getBerthById(
	                        berthId
	                );

	        if (berth == null) {

	            throw new BerthNotFoundException(
	                    "Berth not found."
	            );

	        }

	        while (true) {

	            System.out.println(
	                    "\n========== UPDATE BERTH =========="
	            );

	            System.out.println("NAME");
	            System.out.println("PORT");
	            System.out.println("SAVE");
	            System.out.println("CANCEL");

	            System.out.print(
	                    "\nEnter Operation : "
	            );

	            String operation =
	                    scanner.nextLine()
	                            .trim()
	                            .toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    try {

	                        System.out.print(
	                                "Enter New Berth Name : "
	                        );

	                        String berthName =
	                                scanner.nextLine()
	                                        .trim()
	                                        .toUpperCase();

	                        if (!ValidationClass.validateBerthName(
	                                berthName
	                        )) {

	                            throw new InvalidDataException(
	                                    "Invalid Berth Name."
	                            );

	                        }

	                        berth.setFacilityName(
	                                berthName
	                        );

	                        System.out.println(
	                                "Berth Name Updated Successfully."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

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

	                        berth.setFacilityLocation(
	                                portId
	                        );

	                        System.out.println(
	                                "Port Updated Successfully."
	                        );

	                    } catch (InvalidDataException |
	                             PortNotFoundException exception) {

	                        System.out.println(
	                                exception.getMessage()
	                        );

	                    }

	                    break;

	                case "SAVE":

	                    try {

	                        int rows =
	                                berthDAO.updateBerth(
	                                        berth
	                                );

	                        if (rows <= 0) {

	                            throw new OperationFailedException(
	                                    "Unable to Update Berth."
	                            );

	                        }

	                        session.commit();

	                        System.out.println(
	                                "\nBerth Updated Successfully."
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
	             BerthNotFoundException exception) {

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

	        BerthDAO berthDAO =
	                session.getMapper(
	                        BerthDAO.class
	                );

	        System.out.println(
	                "\n========== DELETE BERTH ==========\n"
	        );

	        System.out.print(
	                "Enter Berth ID : "
	        );

	        String berthId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateBerthId(
	                berthId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Berth ID."
	            );

	        }

	        Berth berth =
	                berthDAO.getBerthById(
	                        berthId
	                );

	        if (berth == null) {

	            throw new BerthNotFoundException(
	                    "Berth not found."
	            );

	        }

	        if (berth.getBerthStatus()
	                == BerthStatus.MAINTENANCE) {

	            throw new OperationFailedException(
	                    "Berth is already Under Maintenance."
	            );

	        }

	        if (berth.isOccupied()) {

	            throw new OperationFailedException(
	                    "Cannot delete an Occupied Berth."
	            );

	        }

	        int rows =
	                berthDAO.deleteBerth(
	                        berthId
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Delete Berth."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nBerth Deleted Successfully."
	        );

	    } catch (InvalidDataException |
	             BerthNotFoundException |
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

	        BerthDAO berthDAO =
	                session.getMapper(
	                        BerthDAO.class
	                );

	        System.out.println(
	                "\n========== VIEW BERTH ==========\n"
	        );

	        System.out.print(
	                "Enter Berth ID : "
	        );

	        String berthId =
	                scanner.nextLine()
	                        .trim()
	                        .toUpperCase();

	        if (!ValidationClass.validateBerthId(
	                berthId
	        )) {

	            throw new InvalidDataException(
	                    "Invalid Berth ID."
	            );

	        }

	        Berth berth =
	                berthDAO.getBerthById(
	                        berthId
	                );

	        if (berth == null) {

	            throw new BerthNotFoundException(
	                    "Berth not found."
	            );

	        }

	        System.out.println(
	                "\n================ BERTH DETAILS ================\n"
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Berth ID",
	                berth.getFacilityId()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Berth Name",
	                berth.getFacilityName()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Port ID",
	                berth.getFacilityLocation()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Occupied",
	                berth.isOccupied()
	        );

	        System.out.printf(
	                "%-20s : %s%n",
	                "Berth Status",
	                berth.getBerthStatus()
	        );

	    } catch (InvalidDataException |
	             BerthNotFoundException exception) {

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

	        BerthDAO berthDAO =
	                session.getMapper(
	                        BerthDAO.class
	                );

	        List<Berth> berthList =
	                berthDAO.getAllBerths();

	        if (berthList == null ||
	                berthList.isEmpty()) {

	            throw new BerthNotFoundException(
	                    "No Berths Found."
	            );

	        }

	        System.out.println(
	                "\n============================== ALL BERTHS ==============================\n"
	        );

	        System.out.printf(
	                "%-10s %-20s %-15s %-15s %-15s%n",
	                "ID",
	                "NAME",
	                "PORT",
	                "OCCUPIED",
	                "STATUS"
	        );

	        System.out.println(
	                "--------------------------------------------------------------------------"
	        );

	        for (Berth berth : berthList) {

	            System.out.printf(
	                    "%-10s %-20s %-15s %-15s %-15s%n",
	                    berth.getFacilityId(),
	                    berth.getFacilityName(),
	                    berth.getFacilityLocation(),
	                    berth.isOccupied(),
	                    berth.getBerthStatus()
	            );

	        }

	    } catch (BerthNotFoundException exception) {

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
//    private static TreeSet<Berth> berthSet =
//            new TreeSet<>(
//                    Comparator.comparing(
//                            Berth::getFacilityId
//                    )
//            );
//    static {
//
//        Berth berth1 = new Berth();
//        berth1.setFacilityId("BER001");
//        berth1.setFacilityName("Container Berth");
//        berth1.setFacilityLocation("Zone A");
//        berth1.setFacilityStatus("AVAILABLE");
//        berth1.setBerthType("CONTAINER");
//        berth1.setBerthCapacity(5000);
//        berth1.setOccupied(false);
//
//        Berth berth2 = new Berth();
//        berth2.setFacilityId("BER002");
//        berth2.setFacilityName("RORO Berth");
//        berth2.setFacilityLocation("Zone B");
//        berth2.setFacilityStatus("AVAILABLE");
//        berth2.setBerthType("RORO");
//        berth2.setBerthCapacity(4000);
//        berth2.setOccupied(false);
//
//        Berth berth3 = new Berth();
//        berth3.setFacilityId("BER003");
//        berth3.setFacilityName("Passenger Berth");
//        berth3.setFacilityLocation("Zone C");
//        berth3.setFacilityStatus("AVAILABLE");
//        berth3.setBerthType("PASSENGER");
//        berth3.setBerthCapacity(3000);
//        berth3.setOccupied(false);
//
//        berthSet.add(berth1);
//        berthSet.add(berth2);
//        berthSet.add(berth3);
//    }
//
//    Scanner scanner = new Scanner(System.in);
//
//    @Override
//    public void updateStatus() {
//
//        System.out.print("Enter Berth Id : ");
//
//        try {
//
//            String berthId = scanner.next().toUpperCase();
//
//            if (!regex.validateBerthId(berthId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Berth Id. Format : BER001"
//                );
//            }
//
//            Berth berth =
//                    berthSet.stream()
//                            .filter(
//                                    currentBerth ->
//                                            currentBerth.getFacilityId()
//                                                    .equalsIgnoreCase(berthId)
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if (berth == null) {
//
//                System.out.println(
//                        "Berth Not Found"
//                );
//
//                return;
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter New Status : AVAILABLE\n" +
//                            "OCCUPIED\n" +
//                            "RESERVED"
//            );
//
//            String status =
//                    scanner.nextLine().toUpperCase();
//
//            berth.setFacilityStatus(status);
//
//            System.out.println(
//                    "Status Updated Successfully"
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
//    public void allocateBerth() {
//
//        System.out.print(
//                "Enter Berth Id : "
//        );
//
//        try {
//
//            String berthId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateBerthId(berthId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Berth Id. Format : BER001"
//                );
//            }
//
//            Berth berth =
//                    berthSet.stream()
//                            .filter(
//                                    currentBerth ->
//                                            currentBerth.getFacilityId()
//                                                    .equalsIgnoreCase(berthId)
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if (berth == null) {
//
//                System.out.println(
//                        "Berth Not Found"
//                );
//
//                return;
//            }
//
//            if (berth.isOccupied()) {
//
//                System.out.println(
//                        "Berth Already Occupied"
//                );
//
//                return;
//            }
//
//            berth.setOccupied(true);
//            berth.setFacilityStatus("OCCUPIED");
//
//            System.out.println(
//                    "Berth Allocated Successfully"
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
//    public void reallocateBerth() {
//
//        System.out.print(
//                "Enter Berth Id : "
//        );
//
//        try {
//
//            String berthId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateBerthId(berthId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Berth Id. Format : BER001"
//                );
//            }
//
//            Berth berth =
//                    berthSet.stream()
//                            .filter(
//                                    currentBerth ->
//                                            currentBerth.getFacilityId()
//                                                    .equalsIgnoreCase(berthId)
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if (berth == null) {
//
//                System.out.println(
//                        "Berth Not Found"
//                );
//
//                return;
//            }
//
//            berth.setOccupied(false);
//
//            System.out.println(
//                    "Previous Allocation Released"
//            );
//
//            berth.setOccupied(true);
//            berth.setFacilityStatus("OCCUPIED");
//
//            System.out.println(
//                    "Berth Reallocated Successfully"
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
//    public void releaseBerth() {
//
//        System.out.print(
//                "Enter Berth Id : "
//        );
//
//        try {
//
//            String berthId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateBerthId(berthId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Berth Id. Format : BER001"
//                );
//            }
//
//            Berth berth =
//                    berthSet.stream()
//                            .filter(
//                                    currentBerth ->
//                                            currentBerth.getFacilityId()
//                                                    .equalsIgnoreCase(berthId)
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if (berth == null) {
//
//                System.out.println(
//                        "Berth Not Found"
//                );
//
//                return;
//            }
//
//            berth.setOccupied(false);
//            berth.setFacilityStatus("AVAILABLE");
//
//            System.out.println(
//                    "Berth Released Successfully"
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
//    public void findBerthById() {
//
//        System.out.print(
//                "Enter Berth Id : "
//        );
//
//        try {
//
//            String berthId =
//                    scanner.next().toUpperCase();
//
//            if (!regex.validateBerthId(berthId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Berth Id. Format : BER001"
//                );
//            }
//
//            Optional<Berth> berth =
//                    berthSet.stream()
//                            .filter(
//                                    currentBerth ->
//                                            currentBerth.getFacilityId()
//                                                    .equalsIgnoreCase(berthId)
//                            )
//                            .findFirst();
//
//            if (berth.isPresent()) {
//
//                System.out.println(
//                        berth.get()
//                );
//
//            }
//            else {
//
//                System.out.println(
//                        "Berth Not Found"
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
//    public void berthAnalytics() {
//
//        int choice;
//
//        do {
//
//            System.out.println(
//                    "\n===== BERTH ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. List Available Berths"
//            );
//
//            System.out.println(
//                    "2. Most Utilized Berth"
//            );
//
//            System.out.println(
//                    "3. Least Utilized Berth"
//            );
//
//            System.out.println(
//                    "4. Any Berth Available"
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
//                    berthSet.stream()
//                            .filter(
//                                    berth ->
//                                            !berth.isOccupied()
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 2:
//
//                    berthSet.stream()
//                            .max(
//                                    Comparator.comparing(
//                                            Berth::getBerthCapacity
//                                    )
//                            )
//                            .ifPresent(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 3:
//
//                    berthSet.stream()
//                            .min(
//                                    Comparator.comparing(
//                                            Berth::getBerthCapacity
//                                    )
//                            )
//                            .ifPresent(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 4:
//
//                    boolean available =
//                            berthSet.stream()
//                                    .anyMatch(
//                                            berth ->
//                                                    !berth.isOccupied()
//                                    );
//
//                    System.out.println(
//                            "Available : "
//                                    + available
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
//        } while (choice != 0);
//    }
//}
