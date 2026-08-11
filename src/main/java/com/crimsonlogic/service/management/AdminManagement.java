package com.crimsonlogic.service.management;

import com.crimsonlogic.exception.OperationNotAllowedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.dao.AdminDAO;
import com.crimsonlogic.dao.BerthDAO;
import com.crimsonlogic.dao.CargoDAO;
import com.crimsonlogic.dao.ContainerDAO;
import com.crimsonlogic.dao.CustomerDAO;
import com.crimsonlogic.dao.CustomsDAO;
import com.crimsonlogic.dao.InvoiceDAO;
import com.crimsonlogic.dao.ScheduleDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.model.implementationclasses.portfacility.Berth;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;
import com.crimsonlogic.model.implementationclasses.user.Admin;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;
import org.apache.ibatis.session.SqlSession;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.dao.VesselDAO;
import com.crimsonlogic.model.compositionclasses.administration.CustomsClearance;
import com.crimsonlogic.model.compositionclasses.administration.Invoice;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.ClearanceStatus;
import com.crimsonlogic.model.enums.PaymentStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.enums.VesselStatus;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class AdminManagement implements Manageable {
    private final Scanner scanner = new Scanner(System.in);
    @Override
    public void createEntity() {

        try {

            throw new OperationNotAllowedException(
                    "Admin creation is restricted. Admin records are managed by the system."
            );

        } catch (OperationNotAllowedException e) {

            System.out.println(e.getMessage());

        }
    }

    @Override
    public void updateEntity() {

        SqlSession session = null;

        try {

            session = MyBatisUtil.getSqlSessionFactory().openSession();

            AdminDAO adminDAO = session.getMapper(AdminDAO.class);

            System.out.print("Enter Admin Name : ");
            String adminName = scanner.nextLine().trim().toUpperCase();
            

            Admin admin = adminDAO.getAdminByName(adminName);

            if (admin == null) {
                throw new UserNotFoundException("Admin not found.");
            }
            System.out.println("admin found with name "+admin.getUserName());
            boolean exit = false;

            while (!exit) {

                System.out.println("\n========== UPDATE ADMIN ==========");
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

                        System.out.print("Enter New Admin Name : ");
                        String updateAdminName = scanner.nextLine().trim().toUpperCase();
                        try {
                            if(ValidationClass.validateAdminName(adminName)){
                                admin.setUserName(updateAdminName);
                                System.out.println("Admin name entered!");
                                break;
                            }
                            throw new InvalidDataException(
                                    "Name must contain only alphabets and spaces (3-50 characters)."
                            );
                        }catch(InvalidDataException exception){
                            System.out.println(exception.getMessage());
                        }
                        break;

                    case "EMAIL":

                        System.out.print("Enter New Admin Email : ");
                        String adminEmail = scanner.nextLine().trim();

                        try {

                            if (ValidationClass.validateEmail(adminEmail)) {
                                admin.setUserEmail(adminEmail);
                                break;
                            }

                            throw new InvalidDataException("Invalid Email Address.");

                        } catch (InvalidDataException exception) {
                            System.out.println(exception.getMessage());
                        }

                        break;

                    case "PHONE":

                        System.out.print("Enter New Phone Number : ");
                        String adminPhNo = scanner.nextLine().trim();

                        try {

                            if (ValidationClass.validatePhoneNumber(adminPhNo)) {
                                admin.setUserPhNo(adminPhNo);
                                break;
                            }

                            throw new InvalidDataException("Phone Number must contain exactly 10 digits and start with 6, 7, 8, or 9.");

                        } catch (InvalidDataException exception) {
                            System.out.println(exception.getMessage());
                        }

                        break;

                    case "PASSWORD":

                        System.out.print("Enter New Password : ");
                        String password = scanner.nextLine().trim();

                        try {

                            if (ValidationClass.validatePassword(password)) {
                                admin.setPassword(password);
                                break;
                            }

                            throw new InvalidDataException("Password must be 8-20 characters long and contain at least one upper case letter and one digit and " +
                                    "one special case character.");

                        } catch (InvalidDataException exception) {
                            System.out.println(exception.getMessage());
                        }

                        break;

                    case "SAVE":

                        int rowsAffected = adminDAO.updateAdmin(admin);

                        if (rowsAffected > 0) {

                            session.commit();
                            System.out.println("\nAdmin Profile Updated Successfully.");

                        } else {

                            System.out.println("\nFailed to Update Admin Profile.");

                        }

                        exit = true;
                        return;

                    case "CANCEL":

                        System.out.println("\nUpdate Operation Cancelled.");
                        exit = true;
                        return;

                    default:

                        System.out.println("\nInvalid Operation. Please Try Again.");
                    
                }

            }

        } catch (UserNotFoundException e) {

            System.out.println(e.getMessage());

        }  finally {

            if (session != null) {
                session.close();
            }

        }
    }

    @Override
    public void deleteEntity() {

        try {

            throw new OperationNotAllowedException(
                    "Admin account cannot be deleted."
            );

        } catch (OperationNotAllowedException e) {

            System.out.println(e.getMessage());

        }
    }

    @Override
    public void viewEntityById() {
        viewAllEntities();
    }


        @Override
        public void viewAllEntities() {

            SqlSession session = null;

            try {

                session = MyBatisUtil.getSqlSessionFactory().openSession();

                AdminDAO adminDAO = session.getMapper(AdminDAO.class);

                List<Admin> adminList = adminDAO.getAllAdmins();

                if (adminList.isEmpty()) {

                    System.out.println("\nNo Admin Records Found.");
                    return;

                }

                System.out.println("\n========== ADMIN LIST ==========\n");

                for (Admin admin : adminList) {

                    System.out.println(admin);
                    System.out.println("---------------------------------------------");

                }

            } catch (Exception e) {

                System.out.println("Unable to retrieve admin records.");

            } finally {

                if (session != null) {
                    session.close();
                }

            }
        }
        public void shipmentAnalytics() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();

                ShipmentDAO shipmentDAO =
                        session.getMapper(
                                ShipmentDAO.class
                        );

                List<Shipment> shipments =
                        shipmentDAO.getAllShipments();

                if (shipments == null ||
                        shipments.isEmpty()) {

                    System.out.println(
                            "\nNo shipment data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== SHIPMENT ANALYTICS =========="
                    );

                    System.out.println(
                            "1. Highest Value Shipment"
                    );

                    System.out.println(
                            "2. Lowest Value Shipment"
                    );

                    System.out.println(
                            "3. Overdue Shipments"
                    );

                    System.out.println(
                            "4. All Shipments Billed"
                    );

                    System.out.println(
                            "5. Immutable Shipment List"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            System.out.println(
                                    "\n===== HIGHEST VALUE SHIPMENT ====="
                            );

                            shipments.stream()
                                    .filter(
                                            shipment ->
                                                    shipment.getInvoice() != null
                                    )
                                    .max(
                                            Comparator.comparing(
                                                    shipment ->
                                                            shipment.getInvoice()
                                                                    .getTotalAmount()
                                            )
                                    )
                                    .ifPresentOrElse(
                                            System.out::println,
                                            () -> System.out.println(
                                                    "No billed shipment found."
                                            )
                                    );

                            break;


                        case "2":

                            System.out.println(
                                    "\n===== LOWEST VALUE SHIPMENT ====="
                            );

                            shipments.stream()
                                    .filter(
                                            shipment ->
                                                    shipment.getInvoice() != null
                                    )
                                    .min(
                                            Comparator.comparing(
                                                    shipment ->
                                                            shipment.getInvoice()
                                                                    .getTotalAmount()
                                            )
                                    )
                                    .ifPresentOrElse(
                                            System.out::println,
                                            () -> System.out.println(
                                                    "No billed shipment found."
                                            )
                                    );

                            break;


                        case "3":

                            System.out.println(
                                    "\n===== OVERDUE SHIPMENTS ====="
                            );

                            shipments.stream()
                                    .filter(
                                            shipment ->
                                                    shipment.getExpectedDeliveryDate()
                                                            != null
                                    )
                                    .filter(
                                            shipment ->
                                                    shipment.getExpectedDeliveryDate()
                                                            .isBefore(
                                                                    LocalDateTime.now()
                                                            )
                                    )
                                    .forEach(
                                            System.out::println
                                    );

                            break;


                        case "4":

                            System.out.println(
                                    "\n===== ALL SHIPMENTS BILLED ====="
                            );

                            boolean allBilled =
                                    shipments.stream()
                                            .allMatch(
                                                    shipment ->
                                                            shipment.getInvoice()
                                                                    != null
                                            );

                            System.out.println(
                                    "All Shipments Billed : "
                                            + allBilled
                            );

                            break;


                        case "5":

                            System.out.println(
                                    "\n===== IMMUTABLE SHIPMENT LIST ====="
                            );

                            List<Shipment> immutableList =
                                    shipments.stream()
                                            .toList();

                            System.out.println(
                                    "Immutable Shipment List Size : "
                                            + immutableList.size()
                            );

                            immutableList.forEach(
                                    System.out::println
                            );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void cargoAnalytics() {

            SqlSession session = null;

            try {

                session = MyBatisUtil
                        .getSqlSessionFactory()
                        .openSession();

                CargoDAO cargoDAO =
                        session.getMapper(CargoDAO.class);

                List<Cargo> cargoList =
                        cargoDAO.getAllCargo();

                if (cargoList == null || cargoList.isEmpty()) {
                    System.out.println("\nNo Cargo Found.");
                    return;
                }

                int choice;

                while (true) {

                    System.out.println(
                            "\n========== CARGO ANALYTICS =========="
                    );

                    System.out.println("1. Filter Hazardous Cargo");
                    System.out.println("2. Sort Cargo By Weight");
                    System.out.println("3. Top 5 Heaviest Cargo");
                    System.out.println("4. Total Cargo Weight");
                    System.out.println("5. Average Cargo Weight");
                    System.out.println("6. Group Cargo By Destination");
                    System.out.println("7. Group Cargo By Customer");
                    System.out.println("8. Distinct Destinations");
                    System.out.println("9. Cargo Weight Statistics");
                    System.out.println("10. Filter Cargo By Destination");
                    System.out.println("11. Generate Cargo Manifest");
                    System.out.println("12. Optional Cargo Lookup");
                    System.out.println("0. Back");

                    System.out.print("Enter Choice : ");
                    choice = scanner.nextInt();

                    switch (choice) {

                        case 1:

                            System.out.println("\n===== HAZARDOUS CARGO =====");

                            cargoList.stream()
                                    .filter(Cargo::isHazardous)
                                    .forEach(System.out::println);

                            break;


                        case 2:

                            System.out.println("\n===== SORTED BY WEIGHT =====");

                            cargoList.stream()
                                    .sorted(
                                            Comparator.comparing(
                                                    Cargo::getCargoWeight
                                            )
                                    )
                                    .forEach(System.out::println);

                            break;


                        case 3:

                            System.out.println("\n===== TOP 5 HEAVIEST CARGO =====");

                            cargoList.stream()
                                    .sorted(
                                            Comparator.comparing(
                                                    Cargo::getCargoWeight
                                            ).reversed()
                                    )
                                    .limit(5)
                                    .forEach(System.out::println);

                            break;


                        case 4:

                            double totalWeight =
                                    cargoList.stream()
                                            .mapToDouble(
                                                    Cargo::getCargoWeight
                                            )
                                            .sum();

                            System.out.println(
                                    "Total Cargo Weight : "
                                            + totalWeight
                            );

                            break;


                        case 5:

                            double averageWeight =
                                    cargoList.stream()
                                            .mapToDouble(
                                                    Cargo::getCargoWeight
                                            )
                                            .average()
                                            .orElse(0);

                            System.out.println(
                                    "Average Cargo Weight : "
                                            + averageWeight
                            );

                            break;


                        case 6:

                            System.out.println(
                                    "\n===== GROUP BY DESTINATION ====="
                            );

                            cargoList.stream()
                                    .collect(
                                            Collectors.groupingBy(
                                                    Cargo::getDestination
                                            )
                                    )
                                    .forEach(
                                            (destination, cargos) ->
                                                    System.out.println(
                                                            destination
                                                                    + " -> "
                                                                    + cargos
                                                    )
                                    );

                            break;


                        case 7:

                            System.out.println(
                                    "\n===== GROUP BY CUSTOMER ====="
                            );

                            cargoList.stream()
                                    .filter(
                                            cargo ->
                                                    cargo.getCustomer() != null
                                    )
                                    .collect(
                                            Collectors.groupingBy(
                                                    cargo ->
                                                            cargo.getCustomer()
                                                                    .getUserName()
                                            )
                                    )
                                    .forEach(
                                            (customer, cargos) ->
                                                    System.out.println(
                                                            customer
                                                                    + " -> "
                                                                    + cargos
                                                    )
                                    );

                            break;


                        case 8:

                            System.out.println(
                                    "\n===== DISTINCT DESTINATIONS ====="
                            );

                            cargoList.stream()
                                    .map(Cargo::getDestination)
                                    .distinct()
                                    .forEach(System.out::println);

                            break;


                        case 9:

                            System.out.println(
                                    "\n===== CARGO WEIGHT STATISTICS ====="
                            );

                            DoubleSummaryStatistics statistics =
                                    cargoList.stream()
                                            .collect(
                                                    Collectors.summarizingDouble(
                                                            Cargo::getCargoWeight
                                                    )
                                            );

                            System.out.println(statistics);

                            break;


                        case 10:

                            scanner.nextLine();

                            System.out.print(
                                    "Enter Destination : "
                            );

                            String destination =
                                    scanner.nextLine()
                                            .trim()
                                            .toUpperCase();

                            System.out.println(
                                    "\n===== CARGO TO "
                                            + destination
                                            + " ====="
                            );

                            cargoList.stream()
                                    .filter(
                                            cargo ->
                                                    cargo.getDestination()
                                                            .equalsIgnoreCase(
                                                                    destination
                                                            )
                                    )
                                    .forEach(System.out::println);

                            break;


                        case 11:

                            System.out.println(
                                    "\n========== CARGO MANIFEST =========="
                            );

                            String manifest =
                                    cargoList.stream()
                                            .map(
                                                    cargo ->
                                                            cargo.getCargoId()
                                                                    + " - "
                                                                    + cargo.getCargoName()
                                            )
                                            .collect(
                                                    Collectors.joining(
                                                            ", "
                                                    )
                                            );

                            System.out.println(manifest);

                            break;


                        case 12:

                            scanner.nextLine();

                            System.out.print(
                                    "Enter Cargo ID : "
                            );

                            String cargoId =
                                    scanner.nextLine()
                                            .trim()
                                            .toUpperCase();

                            Optional<Cargo> optionalCargo =
                                    cargoList.stream()
                                            .filter(
                                                    cargo ->
                                                            cargo.getCargoId()
                                                                    .equalsIgnoreCase(
                                                                            cargoId
                                                                    )
                                            )
                                            .findFirst();

                            optionalCargo.ifPresentOrElse(
                                    System.out::println,
                                    () -> System.out.println(
                                            "Cargo Not Found"
                                    )
                            );

                            break;


                        case 0:

                            return;


                        default:

                            System.out.println(
                                    "Invalid Choice"
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }

        public void containerAnalytics() {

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

                List<Container> containers =
                        containerDAO.getAllContainers();

                if (containers == null ||
                        containers.isEmpty()) {

                    System.out.println(
                            "\nNo container data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== CONTAINER ANALYTICS =========="
                    );

                    System.out.println(
                            "1. Count Containers Per Yard"
                    );

                    System.out.println(
                            "2. FlatMap Containers From Vessels"
                    );

                    System.out.println(
                            "3. Container Utilization"
                    );

                    System.out.println(
                            "4. Count Containers By Status"
                    );

                    System.out.println(
                            "5. Count Containers By Type"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            System.out.println(
                                    "\n===== CONTAINERS PER YARD ====="
                            );

                            containers.stream()
                                    .filter(
                                            container ->
                                                    container.getYard() != null
                                    )
                                    .collect(
                                            Collectors.groupingBy(
                                                    container ->
                                                            container.getYard()
                                                                    .getFacilityName(),
                                                    Collectors.counting()
                                            )
                                    )
                                    .forEach(
                                            (yard, count) ->
                                                    System.out.println(
                                                            yard
                                                                    + " : "
                                                                    + count
                                                    )
                                    );

                            break;


                        case "2":

                            System.out.println(
                                    "\n===== CONTAINERS FROM VESSELS ====="
                            );

                            containers.stream()
                                    .filter(
                                            container ->
                                                    container.getVessel() != null
                                    )
                                    .map(
                                            container ->
                                                    container.getVessel()
                                    )
                                    .distinct()
                                    .forEach(
                                            vessel -> {

                                                System.out.println(
                                                        "\nVessel : "
                                                                + vessel.getAssetName()
                                                );

                                                containers.stream()
                                                        .filter(
                                                                container ->
                                                                        container.getVessel()
                                                                                == vessel
                                                        )
                                                        .forEach(
                                                                container ->
                                                                        System.out.println(
                                                                                "  "
                                                                                        + container.getAssetId()
                                                                        )
                                                        );
                                            }
                                    );

                            break;


                        case "3":

                            System.out.println(
                                    "\n===== CONTAINER UTILIZATION ====="
                            );

                            containers.forEach(
                                    container -> {

                                        double utilization = 0;

                                        if (container.getMaxCapacity() > 0) {

                                            utilization =
                                                    (
                                                            container.getCurrentCapacity()
                                                                    /
                                                            container.getMaxCapacity()
                                                    ) * 100;
                                        }

                                        System.out.printf(
                                                "%-15s : %.2f%%%n",
                                                container.getAssetId(),
                                                utilization
                                        );
                                    }
                            );

                            break;


                        case "4":

                            System.out.println(
                                    "\n===== CONTAINERS BY STATUS ====="
                            );

                            containers.stream()
                                    .collect(
                                            Collectors.groupingBy(
                                                    Container::getContainerStatus,
                                                    Collectors.counting()
                                            )
                                    )
                                    .forEach(
                                            (status, count) ->
                                                    System.out.println(
                                                            status
                                                                    + " : "
                                                                    + count
                                                    )
                                    );

                            break;


                        case "5":

                            System.out.println(
                                    "\n===== CONTAINERS BY TYPE ====="
                            );

                            containers.stream()
                                    .collect(
                                            Collectors.groupingBy(
                                                    Container::getContainerType,
                                                    Collectors.counting()
                                            )
                                    )
                                    .forEach(
                                            (type, count) ->
                                                    System.out.println(
                                                            type
                                                                    + " : "
                                                                    + count
                                                    )
                                    );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void vesselScheduleAnalytics() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();

                VesselDAO vesselDAO =
                        session.getMapper(
                                VesselDAO.class
                        );

                ScheduleDAO scheduleDAO =
                        session.getMapper(
                                ScheduleDAO.class
                        );

                List<Vessel> vessels =
                        vesselDAO.getAllVessels();

                List<Schedule> schedules =
                        scheduleDAO.getAllSchedules();

                if (vessels == null ||
                        vessels.isEmpty()) {

                    System.out.println(
                            "\nNo vessel data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== VESSEL / SCHEDULE ANALYTICS =========="
                    );

                    System.out.println(
                            "1. List Active Vessels"
                    );

                    System.out.println(
                            "2. Sort Vessels By Arrival Time"
                    );

                    System.out.println(
                            "3. Group Vessels By Status"
                    );

                    System.out.println(
                            "4. Earliest Arriving Vessel"
                    );

                    System.out.println(
                            "5. Latest Departing Vessel"
                    );


                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        /*
                         * =====================================
                         * #2 LIST ACTIVE VESSELS
                         * =====================================
                         */

                        case "1":

                            System.out.println(
                                    "\n===== ACTIVE VESSELS ====="
                            );

                            vessels.stream()
                            .filter(
                                    vessel ->
                                            vessel.getVesselStatus() == VesselStatus.DOCKED
                                                    || vessel.getVesselStatus() == VesselStatus.INTRANSIT
                                                    || vessel.getVesselStatus() == VesselStatus.LOADING
                                                    || vessel.getVesselStatus() == VesselStatus.UNLOADING
                            )
                                    .forEach(
                                            System.out::println
                                    );

                            break;


                        /*
                         * =====================================
                         * #5 SORT VESSELS BY ARRIVAL TIME
                         * =====================================
                         *
                         * Arrival information belongs to Schedule.
                         * Therefore we sort schedules using arrivalDate
                         * and display their associated vessel.
                         */

                        case "2":

                            System.out.println(
                                    "\n===== VESSELS SORTED BY ARRIVAL ====="
                            );

                            if (schedules == null ||
                                    schedules.isEmpty()) {

                                System.out.println(
                                        "No schedules available."
                                );

                                break;
                            }

                            schedules.stream()
                                    .filter(
                                            schedule ->
                                                    schedule.getArrivalDateTime()
                                                            != null
                                    )
                                    .sorted(
                                            Comparator.comparing(
                                                    Schedule::getArrivalDateTime
                                            )
                                    )
                                    .forEach(
                                            schedule -> {

                                                System.out.println(
                                                        "\nVessel : "
                                                                + (
                                                                schedule.getVessel()
                                                                        != null
                                                                        ? schedule.getVessel()
                                                                        .getAssetId()
                                                                        : "Not Assigned"
                                                        )
                                                );

                                                System.out.println(
                                                        "Arrival : "
                                                                + schedule.getArrivalDateTime()
                                                );
                                            }
                                    );

                            break;


                        /*
                         * =====================================
                         * #15 GROUP VESSELS BY STATUS
                         * =====================================
                         */

                        case "3":

                            System.out.println(
                                    "\n===== VESSELS BY STATUS ====="
                            );

                            vessels.stream()
                                    .collect(
                                            Collectors.groupingBy(
                                                    vessel ->
                                                            vessel.getVesselStatus(),
                                                    Collectors.counting()
                                            )
                                    )
                                    .forEach(
                                            (status, count) ->
                                                    System.out.println(
                                                            status
                                                                    + " : "
                                                                    + count
                                                    )
                                    );

                            break;


                        /*
                         * =====================================
                         * #22 EARLIEST ARRIVING VESSEL
                         * =====================================
                         */

                        case "4":

                            System.out.println(
                                    "\n===== EARLIEST ARRIVING VESSEL ====="
                            );

                            if (schedules == null ||
                                    schedules.isEmpty()) {

                                System.out.println(
                                        "No schedules available."
                                );

                                break;
                            }

                            schedules.stream()
                                    .filter(
                                            schedule ->
                                                    schedule.getArrivalDateTime()
                                                            != null
                                    )
                                    .min(
                                            Comparator.comparing(
                                                    Schedule::getArrivalDateTime
                                            )
                                    )
                                    .ifPresent(
                                            schedule -> {

                                                System.out.println(
                                                        "Vessel : "
                                                                + (
                                                                schedule.getVessel()
                                                                        != null
                                                                        ? schedule.getVessel()
                                                                        .getAssetId()
                                                                        : "Not Assigned"
                                                        )
                                                );

                                                System.out.println(
                                                        "Arrival : "
                                                                + schedule.getArrivalDateTime()
                                                );
                                            }
                                    );

                            break;


                        /*
                         * =====================================
                         * #23 LATEST DEPARTING VESSEL
                         * =====================================
                         */

                        case "5":

                            System.out.println(
                                    "\n===== LATEST DEPARTING VESSEL ====="
                            );

                            if (schedules == null ||
                                    schedules.isEmpty()) {

                                System.out.println(
                                        "No schedules available."
                                );

                                break;
                            }

                            schedules.stream()
                                    .filter(
                                            schedule ->
                                                    schedule.getDepartureDateTime()
                                                            != null
                                    )
                                    .max(
                                            Comparator.comparing(
                                                    Schedule::getDepartureDateTime
                                            )
                                    )
                                    .ifPresent(
                                            schedule -> {

                                                System.out.println(
                                                        "Vessel : "
                                                                + (
                                                                schedule.getVessel()
                                                                        != null
                                                                        ? schedule.getVessel()
                                                                        .getAssetId()
                                                                        : "Not Assigned"
                                                        )
                                                );

                                                System.out.println(
                                                        "Departure : "
                                                                + schedule.getDepartureDateTime()
                                                );
                                            }
                                    );

                            break;


                        /*
                         * =====================================
                         * #24 FIND DELAYED VESSELS
                         * =====================================
                         */



                        /*
                         * =====================================
                         * BACK
                         * =====================================
                         */

                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {

                    session.close();
                }
            }
        }  

        public void berthAnalytics() {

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

                List<Berth> berths =
                        berthDAO.getAllBerths();

                if (berths == null ||
                        berths.isEmpty()) {

                    System.out.println(
                            "\nNo berth data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== BERTH ANALYTICS =========="
                    );

                    System.out.println(
                            "1. List Available Berths"
                    );

                    System.out.println(
                            "2. Most Utilized Berth"
                    );

                    System.out.println(
                            "3. Least Utilized Berth"
                    );

                    System.out.println(
                            "4. Any Berth Available?"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            System.out.println(
                                    "\n===== AVAILABLE BERTHS ====="
                            );

                            berths.stream()
                                    .filter(
                                            berth ->
                                                    !berth.isOccupied()
                                    )
                                    .forEach(
                                            System.out::println
                                    );

                            break;


                        case "2":

                            System.out.println(
                                    "\n===== MOST UTILIZED BERTH ====="
                            );

                            berths.stream()
                                    .max(
                                            Comparator.comparing(
                                                    Berth::isOccupied
                                            )
                                    )
                                    .ifPresent(
                                            System.out::println
                                    );

                            break;


                        case "3":

                            System.out.println(
                                    "\n===== LEAST UTILIZED BERTH ====="
                            );

                            berths.stream()
                                    .min(
                                            Comparator.comparing(
                                                    Berth::isOccupied
                                            )
                                    )
                                    .ifPresent(
                                            System.out::println
                                    );

                            break;


                        case "4":

                            boolean berthAvailable =
                                    berths.stream()
                                            .anyMatch(
                                                    berth ->
                                                            !berth.isOccupied()
                                            );

                            System.out.println(
                                    "Any Berth Available : "
                                            + berthAvailable
                            );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }

        public void invoiceAnalytics() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();

                InvoiceDAO invoiceDAO =
                        session.getMapper(
                                InvoiceDAO.class
                        );

                List<Invoice> invoices =
                        invoiceDAO.getAllInvoices();

                if (invoices == null ||
                        invoices.isEmpty()) {

                    System.out.println(
                            "\nNo invoice data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== INVOICE ANALYTICS =========="
                    );

                    System.out.println(
                            "1. Total Revenue"
                    );

                    System.out.println(
                            "2. Total Paid Revenue"
                    );

                    System.out.println(
                            "3. Count Paid Invoices"
                    );

                    System.out.println(
                            "4. Count Pending Invoices"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            double totalRevenue =
                                    invoices.stream()
                                            .mapToDouble(
                                                    Invoice::getTotalAmount
                                            )
                                            .sum();

                            System.out.println(
                                    "\nTotal Revenue : "
                                            + totalRevenue
                            );

                            break;


                        case "2":

                            double paidRevenue =
                                    invoices.stream()
                                            .filter(
                                                    invoice ->
                                                            invoice.getPaymentStatus()
                                                                    == PaymentStatus.PAID
                                            )
                                            .mapToDouble(
                                                    Invoice::getTotalAmount
                                            )
                                            .sum();

                            System.out.println(
                                    "\nTotal Paid Revenue : "
                                            + paidRevenue
                            );

                            break;


                        case "3":

                            long paidInvoices =
                                    invoices.stream()
                                            .filter(
                                                    invoice ->
                                                            invoice.getPaymentStatus()
                                                                    == PaymentStatus.PAID
                                            )
                                            .count();

                            System.out.println(
                                    "\nPaid Invoices : "
                                            + paidInvoices
                            );

                            break;


                        case "4":

                            long pendingInvoices =
                                    invoices.stream()
                                            .filter(
                                                    invoice ->
                                                            invoice.getPaymentStatus()
                                                                    == PaymentStatus.PENDING
                                            )
                                            .count();

                            System.out.println(
                                    "\nPending Invoices : "
                                            + pendingInvoices
                            );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void customsAnalytics() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();

                CustomsDAO customsClearanceDAO =
                        session.getMapper(
                                CustomsDAO.class
                        );

                List<CustomsClearance> clearances =
                        customsClearanceDAO.getAllClearances();

                if (clearances == null ||
                        clearances.isEmpty()) {

                    System.out.println(
                            "\nNo customs clearance data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== CUSTOMS ANALYTICS =========="
                    );

                    System.out.println(
                            "1. Partition Cleared vs Pending Customs"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            System.out.println(
                                    "\n===== CUSTOMS STATUS PARTITION ====="
                            );

                            Map<Boolean, List<CustomsClearance>> partitioned =
                                    clearances.stream()
                                            .collect(
                                                    Collectors.partitioningBy(
                                                            clearance ->
                                                                    clearance.getClearanceStatus()
                                                                            == ClearanceStatus.APPROVED
                                                    )
                                            );

                            System.out.println(
                                    "\nCLEARED:"
                            );

                            partitioned
                                    .get(true)
                                    .forEach(
                                            System.out::println
                                    );

                            System.out.println(
                                    "\nPENDING:"
                            );

                            partitioned
                                    .get(false)
                                    .forEach(
                                            System.out::println
                                    );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void destinationRevenueAnalytics() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();

                ShipmentDAO shipmentDAO =
                        session.getMapper(
                                ShipmentDAO.class
                        );

                List<Shipment> shipments =
                        shipmentDAO.getAllShipments();

                if (shipments == null ||
                        shipments.isEmpty()) {

                    System.out.println(
                            "\nNo shipment data available."
                    );

                    return;
                }

                while (true) {

                    System.out.println(
                            "\n========== DESTINATION REVENUE ANALYTICS =========="
                    );

                    System.out.println(
                            "1. Calculate Destination Revenue"
                    );

                    System.out.println(
                            "0. Back"
                    );

                    System.out.print(
                            "\nEnter Choice : "
                    );

                    String choice =
                            scanner.nextLine()
                                    .trim();


                    switch (choice) {

                        case "1":

                            Map<String, Double> destinationRevenue =
                                    shipments.stream()
                                            .filter(
                                                    shipment ->
                                                            shipment.getInvoice() != null
                                            )
                                            .filter(
                                                    shipment ->
                                                            shipment.getCargos() != null
                                                                    &&
                                                            !shipment.getCargos()
                                                                    .isEmpty()
                                            )
                                            .flatMap(
                                                    shipment ->
                                                            shipment.getCargos()
                                                                    .stream()
                                                                    .map(
                                                                            cargo ->
                                                                                    new AbstractMap.SimpleEntry<>(
                                                                                            cargo.getDestination(),
                                                                                            shipment.getInvoice()
                                                                                                    .getTotalAmount()
                                                                                    )
                                                                    )
                                            )
                                            .collect(
                                                    Collector.of(
                                                            HashMap::new,

                                                            (map, entry) ->
                                                                    map.merge(
                                                                            entry.getKey(),
                                                                            entry.getValue(),
                                                                            Double::sum
                                                                    ),

                                                            (map1, map2) -> {

                                                                map2.forEach(
                                                                        (destination, revenue) ->
                                                                                map1.merge(
                                                                                        destination,
                                                                                        revenue,
                                                                                        Double::sum
                                                                                )
                                                                );

                                                                return map1;
                                                            }
                                                    )
                                            );


                            System.out.println(
                                    "\n===== DESTINATION REVENUE ====="
                            );

                            destinationRevenue
                                    .forEach(
                                            (destination, revenue) ->
                                                    System.out.println(
                                                            destination
                                                                    + " : ₹"
                                                                    + revenue
                                                    )
                                    );

                            break;


                        case "0":

                            return;


                        default:

                            System.out.println(
                                    "\nInvalid Choice."
                            );
                    }
                }

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void dashboard() {

            SqlSession session = null;

            try {

                session =
                        MyBatisUtil
                                .getSqlSessionFactory()
                                .openSession();


                /*
                 * ================================
                 * GET DAOs
                 * ================================
                 */

                CustomerDAO customerDAO =
                        session.getMapper(
                                CustomerDAO.class
                        );

                ShipmentDAO shipmentDAO =
                        session.getMapper(
                                ShipmentDAO.class
                        );

                CargoDAO cargoDAO =
                        session.getMapper(
                                CargoDAO.class
                        );

                ContainerDAO containerDAO =
                        session.getMapper(
                                ContainerDAO.class
                        );

                VesselDAO vesselDAO =
                        session.getMapper(
                                VesselDAO.class
                        );

                BerthDAO berthDAO =
                        session.getMapper(
                                BerthDAO.class
                        );

                InvoiceDAO invoiceDAO =
                        session.getMapper(
                                InvoiceDAO.class
                        );


                /*
                 * ================================
                 * FETCH DATA
                 * ================================
                 */

                List<Customer> customers =
                        customerDAO.getAllCustomers();

                List<Shipment> shipments =
                        shipmentDAO.getAllShipments();

                List<Cargo> cargos =
                        cargoDAO.getAllCargo();

                List<Container> containers =
                        containerDAO.getAllContainers();

                List<Vessel> vessels =
                        vesselDAO.getAllVessels();

                List<Berth> berths =
                        berthDAO.getAllBerths();

                List<Invoice> invoices =
                        invoiceDAO.getAllInvoices();


                /*
                 * ================================
                 * NULL SAFETY
                 * ================================
                 */

                if (customers == null) {
                    customers = Collections.emptyList();
                }

                if (shipments == null) {
                    shipments = Collections.emptyList();
                }

                if (cargos == null) {
                    cargos = Collections.emptyList();
                }

                if (containers == null) {
                    containers = Collections.emptyList();
                }

                if (vessels == null) {
                    vessels = Collections.emptyList();
                }

                if (berths == null) {
                    berths = Collections.emptyList();
                }

                if (invoices == null) {
                    invoices = Collections.emptyList();
                }


                /*
                 * ================================
                 * BASIC COUNTS
                 * ================================
                 */

                long availableBerths =
                        berths.stream()
                                .filter(
                                        berth ->
                                                !berth.isOccupied()
                                )
                                .count();


                long occupiedBerths =
                        berths.stream()
                                .filter(
                                        Berth::isOccupied
                                )
                                .count();


                /*
                 * ================================
                 * REVENUE
                 * ================================
                 */

                double totalRevenue =
                        invoices.stream()
                                .mapToDouble(
                                        Invoice::getTotalAmount
                                )
                                .sum();


                double paidRevenue =
                        invoices.stream()
                                .filter(
                                        invoice ->
                                                invoice.getPaymentStatus()
                                                        == PaymentStatus.PAID
                                )
                                .mapToDouble(
                                        Invoice::getTotalAmount
                                )
                                .sum();


                long paidInvoices =
                        invoices.stream()
                                .filter(
                                        invoice ->
                                                invoice.getPaymentStatus()
                                                        == PaymentStatus.PAID
                                )
                                .count();


                long pendingInvoices =
                        invoices.stream()
                                .filter(
                                        invoice ->
                                                invoice.getPaymentStatus()
                                                        == PaymentStatus.PENDING
                                )
                                .count();


                /*
                 * ================================
                 * OVERDUE SHIPMENTS
                 * ================================
                 */

                long overdueShipments =
                        shipments.stream()
                                .filter(
                                        shipment ->
                                                shipment.getExpectedDeliveryDate()
                                                        != null
                                )
                                .filter(
                                        shipment ->
                                                shipment.getExpectedDeliveryDate()
                                                        .isBefore(
                                                                LocalDateTime.now()
                                                        )
                                )
                                .count();


                /*
                 * ================================
                 * DASHBOARD DISPLAY
                 * ================================
                 */

                System.out.println(
                        "\n"
                                + "============================================================"
                );

                System.out.println(
                        "                    ADMIN DASHBOARD"
                );

                System.out.println(
                        "============================================================"
                );


                System.out.println(
                        "\n------------------- MASTER SUMMARY -------------------"
                );

                System.out.println(
                        "Total Customers       : "
                                + customers.size()
                );

                System.out.println(
                        "Total Shipments       : "
                                + shipments.size()
                );

                System.out.println(
                        "Total Cargo           : "
                                + cargos.size()
                );

                System.out.println(
                        "Total Containers      : "
                                + containers.size()
                );

                System.out.println(
                        "Total Vessels         : "
                                + vessels.size()
                );

                System.out.println(
                        "Total Berths          : "
                                + berths.size()
                );


                System.out.println(
                        "\n------------------- BERTH STATUS -------------------"
                );

                System.out.println(
                        "Available Berths      : "
                                + availableBerths
                );

                System.out.println(
                        "Occupied Berths       : "
                                + occupiedBerths
                );


                System.out.println(
                        "\n------------------- BILLING -------------------"
                );

                System.out.printf(
                        "Total Revenue         : ₹%.2f%n",
                        totalRevenue
                );

                System.out.printf(
                        "Paid Revenue          : ₹%.2f%n",
                        paidRevenue
                );

                System.out.println(
                        "Paid Invoices         : "
                                + paidInvoices
                );

                System.out.println(
                        "Pending Invoices      : "
                                + pendingInvoices
                );


                System.out.println(
                        "\n------------------- SHIPMENT STATUS -------------------"
                );

                shipments.stream()
                        .collect(
                                Collectors.groupingBy(
                                        shipment ->
                                                shipment.getShipmentStatus(),
                                        Collectors.counting()
                                )
                        )
                        .forEach(
                                (status, count) ->
                                        System.out.println(
                                                status
                                                        + " : "
                                                        + count
                                        )
                        );


                System.out.println(
                        "\n------------------- VESSEL STATUS -------------------"
                );

                vessels.stream()
                        .collect(
                                Collectors.groupingBy(
                                        vessel ->
                                                vessel.getVesselStatus(),
                                        Collectors.counting()
                                )
                        )
                        .forEach(
                                (status, count) ->
                                        System.out.println(
                                                status
                                                        + " : "
                                                        + count
                                        )
                        );


                System.out.println(
                        "\n------------------- ALERTS -------------------"
                );

                System.out.println(
                        "Overdue Shipments     : "
                                + overdueShipments
                );


                System.out.println(
                        "\n============================================================"
                );

                System.out.println(
                        "                 END OF DASHBOARD"
                );

                System.out.println(
                        "============================================================"
                );

            } finally {

                if (session != null) {
                    session.close();
                }
            }
        }
        
        public void analytics() {

            while (true) {

                System.out.println(
                        "\n========== REPORTS & ANALYTICS =========="
                );

                System.out.println(
                        "1. Shipment Analytics"
                );

                System.out.println(
                        "2. Cargo Analytics"
                );

                System.out.println(
                        "3. Container Analytics"
                );

                System.out.println(
                        "4. Vessel / Schedule Analytics"
                );

                System.out.println(
                        "5. Berth Analytics"
                );

                System.out.println(
                        "6. Invoice Analytics"
                );

                System.out.println(
                        "7. Customs Analytics"
                );

                System.out.println(
                        "8. Destination Revenue Analytics"
                );

                System.out.println(
                        "0. Back"
                );

                System.out.print(
                        "\nEnter Choice : "
                );

                String choice =
                        scanner.nextLine()
                                .trim();


                switch (choice) {

                    case "1":

                        shipmentAnalytics();

                        break;


                    case "2":

                        cargoAnalytics();

                        break;


                    case "3":

                        containerAnalytics();

                        break;


                    case "4":

                        vesselScheduleAnalytics();

                        break;


                    case "5":

                        berthAnalytics();

                        break;


                    case "6":

                        invoiceAnalytics();

                        break;


                    case "7":

                        customsAnalytics();

                        break;


                    case "8":

                        destinationRevenueAnalytics();

                        break;


                    case "0":

                        return;


                    default:

                        System.out.println(
                                "\nInvalid Choice."
                        );
                }
            }
        }
}

