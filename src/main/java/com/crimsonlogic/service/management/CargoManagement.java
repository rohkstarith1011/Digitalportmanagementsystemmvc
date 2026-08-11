package com.crimsonlogic.service.management;

import com.crimsonlogic.dao.CargoDAO;
import com.crimsonlogic.exception.CargoNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.enums.CargoStatus;
import com.crimsonlogic.model.enums.CargoType;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.util.*;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;

public class CargoManagement implements Manageable {
	private static Scanner scanner=new Scanner(System.in);
    Customer customer=new Customer();

	public Cargo createEntity(Customer customer) {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

	        System.out.println("\n========== ADD CARGO ==========");

	        System.out.print("Enter Cargo Name : ");
	        String cargoName = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCargoName(cargoName)) {
	            throw new InvalidDataException(
	                    "Cargo Name must contain only alphabets, numbers and spaces (3-100 characters)."
	            );
	        }

	        CargoType[] cargoTypes = CargoType.values();

	        System.out.println("\nSelect Cargo Type:");

	        for (int i = 0; i < cargoTypes.length; i++) {
	            System.out.println((i + 1) + ". " + cargoTypes[i]);
	        }

	        System.out.print("Enter Number Choice : ");
	        int choice = Integer.parseInt(scanner.nextLine().trim());

	        if (choice < 1 || choice > cargoTypes.length) {
	            throw new InvalidDataException("Invalid Cargo Type Selected.");
	        }

	        CargoType cargoType = cargoTypes[choice - 1];

	        System.out.print("Enter Cargo Weight (Kg): ");
	        double cargoWeight = Double.parseDouble(scanner.nextLine().trim());

	        if (!ValidationClass.validateCargoWeight(cargoWeight)) {
	            throw new InvalidDataException(
	                    "Cargo Weight must be greater than 0 and not exceed 50000 Kg."
	            );
	        }

	        System.out.print("Enter Destination : ");
	        String destination = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateDestination(destination)) {
	            throw new InvalidDataException(
	                    "Destination must contain only alphabets and spaces (3-100 characters)."
	            );
	        }

	        System.out.print("Is Hazardous (YES/NO) : ");
	        String hazardousInput = scanner.nextLine().trim().toUpperCase();

	        if (!hazardousInput.equals("YES") && !hazardousInput.equals("NO")) {
	            throw new InvalidDataException("Please enter YES or NO.");
	        }

	        boolean hazardous = hazardousInput.equals("YES");

	        Cargo cargo = new Cargo();

	        cargo.setCargoId(IdGenerator.generateCargoId());
	        cargo.setCargoName(cargoName);
	        cargo.setCargoType(cargoType);
	        cargo.setCargoWeight(cargoWeight);
	        cargo.setDestination(destination);
	        cargo.setHazardous(hazardous);

	        // Automatically assigned by the system
	        cargo.setCargoStatus(CargoStatus.PENDING);
	        cargo.setCustomer(customer);

	        try {

	            int rows = cargoDAO.addCargo(cargo);

	            if (rows <= 0) {
	                throw new OperationFailedException("Unable to Create Cargo.");
	            }

	            session.commit();

	            System.out.println("\nCargo Added Successfully.");
	            System.out.println("Your Cargo ID : " + cargo.getCargoId());
	            return cargo;

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());

	        }

	    } catch (InvalidDataException exception) {

	        System.out.println(exception.getMessage());

	    } catch (NumberFormatException exception) {

	        System.out.println("Please Enter a Valid Numeric Choice.");

	    }  finally {

	        if (session != null) {
	            session.close();
	        }

	    }

	    return null;
	}


	@Override
	public void updateEntity() {

	    SqlSession session = null;

	    try {

	        session = MyBatisUtil.getSqlSessionFactory().openSession();

	        CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

	        System.out.print("Enter Cargo ID : ");
	        String cargoId = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCargoId(cargoId)) {
	            throw new InvalidDataException("Invalid Cargo ID.");
	        }

	        Cargo cargo = cargoDAO.getCargoById(cargoId);

	        if (cargo == null) {
	            throw new CargoNotFoundException("Cargo not found.");
	        }

	        try {
	        	if (cargo.getShipment() != null) {
	                throw new OperationFailedException(
	                        "Cargo cannot be updated after shipment has been booked."
	                );
	            }

	            if (cargo.getCargoStatus() != CargoStatus.PENDING) {
	                throw new OperationFailedException(
	                        "Only cargos with PENDING status can be updated."
	                );
	            }
	           

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());
	            return;

	        }

	        boolean exit = false;

	        while (!exit) {

	            System.out.println("\n========== UPDATE CARGO ==========");
	            System.out.println("NAME");
	            System.out.println("TYPE");
	            System.out.println("WEIGHT");
	            System.out.println("DESTINATION");
	            System.out.println("HAZARDOUS");
	            System.out.println("SAVE");
	            System.out.println("CANCEL");

	            System.out.print("\nEnter Operation : ");

	            String operation = scanner.nextLine().trim().toUpperCase();

	            switch (operation) {

	                case "NAME":

	                    System.out.print("Enter New Cargo Name : ");
	                    String cargoName = scanner.nextLine().trim().toUpperCase();

	                    try {

	                        if (ValidationClass.validateCargoName(cargoName)) {
	                            cargo.setCargoName(cargoName);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Cargo Name must contain only alphabets, numbers and spaces (3-100 characters)."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "TYPE":

	                    CargoType[] cargoTypes = CargoType.values();

	                    System.out.println("\nSelect Cargo Type:");

	                    for (int i = 0; i < cargoTypes.length; i++) {
	                        System.out.println((i + 1) + ". " + cargoTypes[i]);
	                    }

	                    try {

	                        System.out.print("Enter Choice : ");

	                        int choice = Integer.parseInt(scanner.nextLine().trim());

	                        if (choice < 1 || choice > cargoTypes.length) {
	                            throw new InvalidDataException("Invalid Cargo Type.");
	                        }

	                        cargo.setCargoType(cargoTypes[choice - 1]);

	                    } catch (Exception exception) {

	                        System.out.println("Invalid Cargo Type.");

	                    }

	                    break;

	                case "WEIGHT":

	                    try {

	                        System.out.print("Enter New Cargo Weight (Kg): ");

	                        double weight = Double.parseDouble(scanner.nextLine().trim());

	                        if (ValidationClass.validateCargoWeight(weight)) {
	                            cargo.setCargoWeight(weight);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Cargo Weight must be greater than 0 and not exceed 50000 Kg."
	                        );

	                    } catch (InvalidDataException | NumberFormatException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "DESTINATION":

	                    System.out.print("Enter New Destination : ");
	                    String destination = scanner.nextLine().trim().toUpperCase();

	                    try {

	                        if (ValidationClass.validateDestination(destination)) {
	                            cargo.setDestination(destination);
	                            break;
	                        }

	                        throw new InvalidDataException(
	                                "Destination must contain only alphabets and spaces (3-100 characters)."
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "HAZARDOUS":

	                    try {

	                        System.out.print("Is Hazardous (YES/NO) : ");

	                        String hazardousInput =
	                                scanner.nextLine().trim().toUpperCase();

	                        if (!hazardousInput.equals("YES") &&
	                                !hazardousInput.equals("NO")) {

	                            throw new InvalidDataException(
	                                    "Please Enter YES or NO."
	                            );

	                        }

	                        cargo.setHazardous(
	                                hazardousInput.equals("YES")
	                        );

	                    } catch (InvalidDataException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    break;

	                case "SAVE":

	                    try {

	                        int rowsAffected = cargoDAO.updateCargo(cargo);

	                        if (rowsAffected <= 0) {
	                            throw new OperationFailedException(
	                                    "Unable to Update Cargo."
	                            );
	                        }

	                        session.commit();

	                        System.out.println("\nCargo Updated Successfully.");

	                    } catch (OperationFailedException exception) {

	                        System.out.println(exception.getMessage());

	                    }

	                    return;

	                case "CANCEL":

	                    System.out.println("\nUpdate Operation Cancelled.");
	                    return;

	                default:

	                    System.out.println("\nInvalid Operation. Please Try Again.");

	            }

	        }

	    } catch (CargoNotFoundException |
	             InvalidDataException exception) {

	        System.out.println(exception.getMessage());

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

	        CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

	        System.out.print("Enter Cargo ID : ");
	        String cargoId = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCargoId(cargoId)) {
	            throw new InvalidDataException("Invalid Cargo ID.");
	        }

	        Cargo cargo = cargoDAO.getCargoById(cargoId);

	        if (cargo == null) {
	            throw new CargoNotFoundException("Cargo not found.");
	        }

	        try {

	            if (cargo.getCargoStatus() == CargoStatus.CANCELLED) {
	                throw new OperationFailedException(
	                        "Cargo has already been cancelled."
	                );
	            }

	            if (cargo.getShipment() != null) {
	                throw new OperationFailedException(
	                        "Cargo cannot be cancelled after shipment has been booked."
	                );
	            }

	            if (cargo.getContainer() != null) {
	                throw new OperationFailedException(
	                        "Cargo cannot be cancelled after it has been assigned to a container."
	                );
	            }

	            if (cargo.getCargoStatus() != CargoStatus.PENDING) {
	                throw new OperationFailedException(
	                        "Only cargos with PENDING status can be cancelled."
	                );
	            }

	            int rowsAffected = cargoDAO.cancelCargo(cargoId);

	            if (rowsAffected <= 0) {
	                throw new OperationFailedException(
	                        "Unable to Cancel Cargo."
	                );
	            }

	            session.commit();

	            System.out.println("\nCargo Cancelled Successfully.");

	        } catch (OperationFailedException exception) {

	            System.out.println(exception.getMessage());

	        }

	    } catch (CargoNotFoundException |
	             InvalidDataException exception) {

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

	        CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

	        System.out.print("Enter Cargo ID : ");
	        String cargoId = scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateCargoId(cargoId)) {
	            throw new InvalidDataException("Invalid Cargo ID.");
	        }

	        Cargo cargo = cargoDAO.getCargoByIdAndCustomer(
	                cargoId,
	                customer.getUserId()
	        );

	        if (cargo == null) {
	            throw new CargoNotFoundException(
	                    "Cargo not found or you are not authorized to access it."
	            );
	        }

	        System.out.println("\n========== CARGO DETAILS ==========\n");

	        System.out.println(cargo);

	    } catch (CargoNotFoundException |
	             InvalidDataException exception) {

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

	        CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

	        List<Cargo> cargoList =
	                cargoDAO.getCargoByCustomer(customer.getUserId());

	        if (cargoList == null || cargoList.isEmpty()) {

	            System.out.println("\nNo Cargo Records Found.");

	            return;

	        }

	        System.out.println("\n============================================== MY CARGO ==============================================\n");

	        System.out.printf("%-10s %-20s %-15s %-12s %-18s %-12s %-12s%n",
	                "Cargo ID",
	                "Cargo Name",
	                "Type",
	                "Weight",
	                "Destination",
	                "Status",
	                "Shipment");

	        System.out.println("-------------------------------------------------------------------------------------------------------");

	        for (Cargo cargo : cargoList) {

	            System.out.printf("%-10s %-20s %-15s %-12.2f %-18s %-12s %-12s%n",

	                    cargo.getCargoId(),

	                    cargo.getCargoName(),

	                    cargo.getCargoType(),

	                    cargo.getCargoWeight(),

	                    cargo.getDestination(),

	                    cargo.getCargoStatus(),

	                    cargo.getShipment() != null
	                            ? cargo.getShipment().getShipmentId()
	                            : "NOT BOOKED");

	        }

	    } catch (Exception exception) {

	        System.out.println("Unable to Retrieve Cargo Details.");

	    } finally {

	        if (session != null) {

	            session.close();

	        }

	    }

	}


	@Override
	public void createEntity() {
		// TODO Auto-generated method stub
		
	}


//    public void cargoAnalytics() {
//
//        int choice;
//
//        while (true) {
//
//            System.out.println(
//                    "\n===== CARGO ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Filter Hazardous Cargo"
//            );
//
//            System.out.println(
//                    "2. Sort Cargo By Weight"
//            );
//
//            System.out.println(
//                    "3. Top 5 Heaviest Cargo"
//            );
//
//            System.out.println(
//                    "4. Total Cargo Weight"
//            );
//
//            System.out.println(
//                    "5. Average Cargo Weight"
//            );
//
//            System.out.println(
//                    "6. Group Cargo By Destination"
//            );
//
//            System.out.println(
//                    "7. Group Cargo By Customer"
//            );
//
//            System.out.println(
//                    "8. Distinct Destinations"
//            );
//
//            System.out.println(
//                    "9. Cargo Weight Statistics"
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
//                            "\nHazardous Cargo"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .filter(
//                                    Cargo::isHazardous
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 2:
//
//                    System.out.println(
//                            "\nSorted Cargo By Weight"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .sorted(
//                                    Comparator.comparing(
//                                            Cargo::getCargoWeight
//                                    )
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
//                            "\nTop 5 Heaviest Cargo"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .sorted(
//                                    Comparator.comparing(
//                                            Cargo::getCargoWeight
//                                    ).reversed()
//                            )
//                            .limit(5)
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 4:
//
//                    double totalWeight =
//                            cargoMap.values()
//                                    .stream()
//                                    .mapToDouble(
//                                            Cargo::getCargoWeight
//                                    )
//                                    .sum();
//
//                    System.out.println(
//                            "Total Cargo Weight : "
//                                    + totalWeight
//                    );
//
//                    break;
//
//                case 5:
//
//                    double averageWeight =
//                            cargoMap.values()
//                                    .stream()
//                                    .mapToDouble(
//                                            Cargo::getCargoWeight
//                                    )
//                                    .average()
//                                    .orElse(0);
//
//                    System.out.println(
//                            "Average Cargo Weight : "
//                                    + averageWeight
//                    );
//
//                    break;
//
//                case 6:
//
//                    System.out.println(
//                            "\nGroup Cargo By Destination"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .collect(
//                                    Collectors.groupingBy(
//                                            Cargo::getDestination
//                                    )
//                            )
//                            .forEach(
//                                    (destination, cargoList) ->
//                                            System.out.println(
//                                                    destination
//                                                            + " -> "
//                                                            + cargoList
//                                            )
//                            );
//
//                    break;
//
//                case 7:
//
//                    System.out.println(
//                            "\nGroup Cargo By Customer"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .filter(
//                                    cargo ->
//                                            cargo.getCustomer() != null
//                            )
//                            .collect(
//                                    Collectors.groupingBy(
//                                            cargo ->
//                                                    cargo.getCustomer()
//                                                            .getUserName()
//                                    )
//                            )
//                            .forEach(
//                                    (customer, cargoList) ->
//                                            System.out.println(
//                                                    customer
//                                                            + " -> "
//                                                            + cargoList
//                                            )
//                            );
//
//                    break;
//
//                case 8:
//
//                    System.out.println(
//                            "\nDistinct Destinations"
//                    );
//
//                    cargoMap.values()
//                            .stream()
//                            .map(
//                                    Cargo::getDestination
//                            )
//                            .distinct()
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 9:
//
//                    System.out.println(
//                            "\nCargo Weight Statistics"
//                    );
//
//                    DoubleSummaryStatistics statistics =
//                            cargoMap.values()
//                                    .stream()
//                                    .collect(
//                                            Collectors.summarizingDouble(
//                                                    Cargo::getCargoWeight
//                                            )
//                                    );
//
//                    System.out.println(
//                            statistics
//                    );
//
//                    break;
//
//                case 0:
//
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
////
////        33 Optional lookup
//public void optionalCargoLookup() {
//
//    System.out.print("Enter Cargo Id : ");
//    try {
//        String cargoId = scanner.next().toUpperCase();
//        if (!regex.validateCargoId(cargoId)) {
//            throw new InvalidDataException(
//                    "Invalid Cargo Id. Format : CAR001");
//        }
//        Optional<Cargo> optionalCargo = Optional.ofNullable(cargoMap.get(cargoId));
//
//        optionalCargo.ifPresentOrElse(System.out::println,
//                () -> System.out.println("Cargo Not Found")
//        );
//    }catch(InvalidDataException msg){
//        System.out.println(msg.getMessage());
//    }
//}
//
}
