package com.crimsonlogic.service.management;

import com.crimsonlogic.dao.BerthDAO;
import com.crimsonlogic.dao.CargoDAO;
import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.dao.ScheduleDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.dao.VesselDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.PortNotFoundException;
import com.crimsonlogic.exception.ScheduleNotFoundException;
import com.crimsonlogic.exception.ShipmentNotFoundException;
import com.crimsonlogic.exception.VesselNotFoundException;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.ScheduleStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.enums.VesselStatus;
import com.crimsonlogic.model.enums.VesselType;
import com.crimsonlogic.model.implementationclasses.portfacility.Berth;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

//
public class ScheduleManagement implements Manageable {
	private static Scanner scanner = new Scanner(System.in);

	@Override
	public void createEntity() {

		SqlSession session = null;

		try {

			session = MyBatisUtil.getSqlSessionFactory().openSession();

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

			ShipmentDAO shipmentDAO = session.getMapper(ShipmentDAO.class);

			CargoDAO cargoDAO = session.getMapper(CargoDAO.class);

			PortDAO portDAO = session.getMapper(PortDAO.class);

			System.out.println("\n========== CREATE SCHEDULE ==========");

			/*
			 * ========================================= DISPLAY BOOKED SHIPMENTS
			 * =========================================
			 */

			List<Shipment> shipmentList = shipmentDAO.getAllShipments().stream()
					.filter(shipment -> shipment.getShipmentStatus() == ShipmentStatus.BOOKED).toList();

			if (shipmentList == null || shipmentList.isEmpty()) {

				throw new OperationFailedException("No BOOKED shipments are available for scheduling.");

			}

			System.out.println("\n========== BOOKED SHIPMENTS ==========\n");

			System.out.printf("%-12s %-20s %-20s%n", "SHIPMENT ID", "CUSTOMER", "DESTINATION");

			System.out.println("--------------------------------------------------------------");

			/*
			 * ========================================= DISPLAY DESTINATION FROM CARGO
			 * =========================================
			 */

			for (Shipment shipment : shipmentList) {

				List<Cargo> cargoList = cargoDAO.getCargoByShipment(shipment.getShipmentId());

				String destination = "UNKNOWN";

				if (cargoList != null && !cargoList.isEmpty()) {

					destination = cargoList.get(0).getDestination().toUpperCase();

				}

				System.out.printf("%-12s %-20s %-20s%n", shipment.getShipmentId(),
						shipment.getCustomer() != null ? shipment.getCustomer().getUserName() : "UNKNOWN", destination);

			}

			/*
			 * ========================================= SELECT SHIPMENT
			 * =========================================
			 */

			System.out.print("\nEnter Shipment ID : ");

			String shipmentId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateShipmentId(shipmentId)) {

				throw new InvalidDataException("Invalid Shipment ID.");

			}

			Shipment selectedShipment = shipmentDAO.getShipmentById(shipmentId);

			if (selectedShipment == null) {

				throw new ShipmentNotFoundException("Shipment not found.");

			}

			if (selectedShipment.getShipmentStatus() != ShipmentStatus.BOOKED) {

				throw new OperationFailedException("Only BOOKED shipments can be scheduled.");

			}

			/*
			 * ========================================= GET CARGO LINKED TO SHIPMENT
			 * =========================================
			 */

			List<Cargo> cargoList = cargoDAO.getCargoByShipment(shipmentId);

			if (cargoList == null || cargoList.isEmpty()) {

				throw new OperationFailedException("No Cargo is linked to this Shipment.");

			}

			/*
			 * ========================================= DETERMINE DESTINATION
			 * =========================================
			 */

			String destination = cargoList.get(0).getDestination().trim().toUpperCase();

			/*
			 * ========================================= VALIDATE ALL CARGO DESTINATIONS
			 * =========================================
			 */

			boolean sameDestination = cargoList.stream()
					.allMatch(cargo -> cargo.getDestination().trim().equalsIgnoreCase(destination));

			if (!sameDestination) {

				throw new OperationFailedException("Shipment contains Cargo with different destinations.");

			}

			System.out.println("\nSelected Shipment : " + shipmentId);

			System.out.println("Customer          : "
					+ (selectedShipment.getCustomer() != null ? selectedShipment.getCustomer().getUserName()
							: "UNKNOWN"));

			System.out.println("Destination       : " + destination);

			/*
			 * ========================================= FIND DESTINATION PORT
			 * =========================================
			 */

			List<Port> portList = portDAO.getAllPorts();

			Port toPort = null;

			for (Port port : portList) {

				if (port.getPortCountry() != null && port.getPortCountry().trim().equalsIgnoreCase(destination)) {

					toPort = port;

					break;

				}

			}

			if (toPort == null) {

				throw new PortNotFoundException("No Port found for destination : " + destination);

			}

			System.out.println("\nDestination Port : " + toPort.getFacilityId() + " - " + toPort.getFacilityName());

			/*
			 * ========================================= DISPLAY ORIGIN PORTS
			 * =========================================
			 */

			System.out.println("\n========== SELECT ORIGIN PORT ==========\n");

			System.out.printf("%-10s %-25s %-20s %-20s%n", "ID", "PORT NAME", "CITY", "COUNTRY");

			System.out.println("--------------------------------------------------------------------------");

			for (Port port : portList) {

				if (!port.getFacilityId().equalsIgnoreCase(toPort.getFacilityId())) {

					System.out.printf("%-10s %-25s %-20s %-20s%n", port.getFacilityId(), port.getFacilityName(),
							port.getFacilityLocation(), port.getPortCountry());

				}

			}

			/*
			 * ========================================= SELECT ORIGIN PORT
			 * =========================================
			 */

			System.out.print("\nEnter From Port ID : ");

			String fromPortId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validatePortId(fromPortId)) {

				throw new InvalidDataException("Invalid From Port ID.");

			}

			Port fromPort = portDAO.getPortById(fromPortId);

			if (fromPort == null) {

				throw new PortNotFoundException("From Port not found.");

			}

			if (fromPort.getFacilityId().equalsIgnoreCase(toPort.getFacilityId())) {

				throw new OperationFailedException("Origin and Destination Ports cannot be the same.");

			}

			/*
			 * ========================================= DATE & TIME
			 * =========================================
			 */

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

			System.out.print("\nEnter Departure Date & Time (dd-MM-yyyy HH:mm): ");

			LocalDateTime departureDateTime = LocalDateTime.parse(scanner.nextLine().trim(), formatter);

			if (!ValidationClass.validateDepartureDateTime(departureDateTime)) {

				throw new InvalidDataException("Departure Date & Time cannot be before the current Date & Time.");

			}

			System.out.print("Enter Arrival Date & Time (dd-MM-yyyy HH:mm): ");

			LocalDateTime arrivalDateTime = LocalDateTime.parse(scanner.nextLine().trim(), formatter);

			if (!ValidationClass.validateArrivalDateTime(departureDateTime, arrivalDateTime)) {

				throw new InvalidDataException("Arrival Date & Time must be after Departure Date & Time.");

			}

			/*
			 * ========================================= CREATE SCHEDULE
			 * =========================================
			 */

			Schedule schedule = new Schedule();

			schedule.setScheduleId(IdGenerator.generateScheduleId());

			schedule.setFromPort(fromPort);

			schedule.setToPort(toPort);

			schedule.setDepartureDateTime(departureDateTime);

			schedule.setArrivalDateTime(arrivalDateTime);

			schedule.setScheduleStatus(ScheduleStatus.SCHEDULED);

			schedule.setVessel(null);

			schedule.setBerth(null);

			/*
			 * ========================================= INSERT SCHEDULE
			 * =========================================
			 */

			int scheduleRows = scheduleDAO.addSchedule(schedule);

			if (scheduleRows <= 0) {

				throw new OperationFailedException("Unable to Create Schedule.");

			}

			/*
			 * ========================================= ASSIGN SCHEDULE TO SHIPMENT
			 * =========================================
			 */

			selectedShipment.setSchedule(schedule);

			selectedShipment.setShipmentStatus(ShipmentStatus.SCHEDULED);

			int shipmentRows = shipmentDAO.assignScheduleToShipment(selectedShipment);

			if (shipmentRows <= 0) {

				throw new OperationFailedException("Unable to Assign Schedule to Shipment.");

			}

			/*
			 * ========================================= UPDATE SHIPMENT STATUS
			 * =========================================
			 */

			int statusRows = shipmentDAO.updateShipment(selectedShipment);

			if (statusRows <= 0) {

				throw new OperationFailedException("Unable to Update Shipment Status.");

			}

			/*
			 * ========================================= COMMIT
			 * =========================================
			 */

			session.commit();

			System.out.println("\n==============================================");

			System.out.println("       SCHEDULE CREATED SUCCESSFULLY");

			System.out.println("==============================================");

			System.out.println("Shipment ID      : " + selectedShipment.getShipmentId());

			System.out.println("Schedule ID      : " + schedule.getScheduleId());

			System.out.println("From Port        : " + fromPort.getFacilityName());

			System.out.println("To Port          : " + toPort.getFacilityName());

			System.out.println("Departure        : " + departureDateTime);

			System.out.println("Arrival          : " + arrivalDateTime);

			System.out.println("Shipment Status  : " + selectedShipment.getShipmentStatus());

		} catch (DateTimeParseException | InvalidDataException | PortNotFoundException | ShipmentNotFoundException
				| OperationFailedException exception) {

			if (session != null) {

				session.rollback();

			}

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
		PortDAO portDAO = session.getMapper(PortDAO.class);
		try {

			session = MyBatisUtil.getSqlSessionFactory().openSession();

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);
			ShipmentDAO shipmentDAO = session.getMapper(ShipmentDAO.class);

			System.out.print("Enter Schedule ID : ");

			String scheduleId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateScheduleId(scheduleId)) {

				throw new InvalidDataException("Invalid Schedule ID.");

			}

			Schedule schedule = scheduleDAO.getScheduleById(scheduleId);

			if (schedule == null) {

				throw new ScheduleNotFoundException("Schedule with id" + (String) scheduleId + "doesnt exist");

			}

			if (schedule.getScheduleStatus() == ScheduleStatus.CANCELLED) {

				throw new OperationFailedException("Cancelled Schedule cannot be updated.");

			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
			List<Shipment> affectedShipments = new ArrayList<>();
			while (true) {

				System.out.println("\n========== UPDATE SCHEDULE ==========");

				System.out.println("ARRIVAL DATE");
				System.out.println("DEPARTURE DATE");
				System.out.println("FROM PORT");
				System.out.println("TO PORT");
				System.out.println("STATUS");
				System.out.println("SAVE");
				System.out.println("CANCEL");

				System.out.print("\nEnter Operation : ");

				String operation = scanner.nextLine().trim().toUpperCase();

				switch (operation) {

				case "DEPARTURE":

					try {

						System.out.print("Enter Departure Date & Time (dd-MM-yyyy HH:mm): ");

						LocalDateTime departure = LocalDateTime.parse(scanner.nextLine().trim(), formatter);

						if (!ValidationClass.validateDepartureDateTime(departure)) {

							throw new InvalidDataException(
									"Departure Date & Time cannot be before current Date & Time.");

						}

						if (!departure.isBefore(schedule.getArrivalDateTime())) {

							throw new InvalidDataException("Departure must be before Arrival.");

						}

						schedule.setDepartureDateTime(departure);

						System.out.println("Departure Updated Successfully.");

					} catch (Exception exception) {

						System.out.println(exception.getMessage());

					}

					break;

				case "FROM PORT":

					System.out.print("Enter New From Port ID : ");

					String fromPortId = scanner.nextLine().trim().toUpperCase();

					if (!ValidationClass.validatePortId(fromPortId)) {

						throw new InvalidDataException("Invalid Port ID.");

					}

					Port fromPort = portDAO.getPortById(fromPortId);

					if (fromPort == null) {

						throw new PortNotFoundException("Port not found.");

					}

					schedule.setFromPort(fromPort);

					System.out.println("From Port Updated Successfully.");

					break;

				case "TO PORT":

					System.out.print("Enter New To Port ID : ");

					String toPortId = scanner.nextLine().trim().toUpperCase();

					if (!ValidationClass.validatePortId(toPortId)) {

						throw new InvalidDataException("Invalid Port ID.");

					}

					Port toPort = portDAO.getPortById(toPortId);

					if (toPort == null) {

						throw new PortNotFoundException("Port not found.");

					}

					schedule.setToPort(toPort);

					System.out.println("To Port Updated Successfully.");

					break;

				case "ARRIVAL":

					try {

						System.out.print("Enter Arrival Date & Time (dd-MM-yyyy HH:mm): ");

						LocalDateTime arrival = LocalDateTime.parse(scanner.nextLine().trim(), formatter);

						if (!ValidationClass.validateArrivalDateTime(schedule.getDepartureDateTime(), arrival)) {

							throw new InvalidDataException("Arrival must be after Departure.");

						}

						schedule.setArrivalDateTime(arrival);

						affectedShipments.clear();

						List<Shipment> shipments = shipmentDAO.getShipmentBySchedule(schedule.getScheduleId());

						for (Shipment shipment : shipments) {

							if (arrival.isAfter(shipment.getExpectedDeliveryDate())) {

								shipment.setExpectedDeliveryDate(

										arrival.plusDays(1).withHour(9).withMinute(0).withSecond(0).withNano(0)

								);

								affectedShipments.add(shipment);

							}

						}

						System.out.println("Arrival Updated Successfully.");

					} catch (Exception exception) {

						System.out.println(exception.getMessage());

					}

					break;

				case "STATUS":

					System.out.print("Enter New Schedule Status : ");

					String status = scanner.nextLine().trim().toUpperCase();

					ScheduleStatus newStatus;

					try {

						newStatus = ScheduleStatus.valueOf(status);

					} catch (IllegalArgumentException exception) {

						System.out.println("Invalid Schedule Status.");

						break;

					}

					/*
					 * ============================ STATUS TRANSITION VALIDATION
					 * ============================
					 */

					if (schedule.getScheduleStatus() == ScheduleStatus.COMPLETED) {

						System.out.println("Completed Schedule cannot be modified.");

						break;

					}

					if (newStatus == ScheduleStatus.COMPLETED) {

						if (schedule.getVessel() == null) {

							System.out.println("Cannot complete Schedule without an assigned Vessel.");

							break;

						}

						if (schedule.getBerth() == null) {

							System.out.println("Cannot complete Schedule without an assigned Berth.");

							break;

						}

					}

					schedule.setScheduleStatus(newStatus);

					System.out.println("Schedule Status Updated Successfully.");

					break;
				case "SAVE":
					if (schedule.getScheduleStatus() == ScheduleStatus.COMPLETED) {

						if (schedule.getBerth() != null) {

							BerthDAO berthDAO = session.getMapper(BerthDAO.class);

							int berthRows = berthDAO.releaseBerth(schedule.getBerth().getFacilityId());

							if (berthRows <= 0) {

								throw new OperationFailedException("Unable to Release Berth.");

							}

						}

					}

					try {

						int rows = scheduleDAO.updateSchedule(schedule);

						if (rows <= 0) {

							throw new OperationFailedException("Unable to Update Schedule.");

						}

						for (Shipment shipment : affectedShipments) {

							int shipmentRows = shipmentDAO.updateShipment(shipment);

							if (shipmentRows <= 0) {

								throw new OperationFailedException("Unable to Update Shipment Expected Delivery.");

							}

						}

						session.commit();

						System.out.println("\nSchedule Updated Successfully.");

						if (!affectedShipments.isEmpty()) {

							System.out.println(
									"Expected Delivery Date updated for " + affectedShipments.size() + " Shipment(s).");

						}

					} catch (OperationFailedException exception) {

						session.rollback();

						System.out.println(exception.getMessage());

					}

					return;

				case "CANCEL":

					System.out.println("\nUpdate Operation Cancelled.");

					return;

				default:

					System.out.println("\nInvalid Operation.");

				}

			}

		} catch (ScheduleNotFoundException | InvalidDataException | OperationFailedException exception) {

			System.out.println(exception.getMessage());

		} catch (PortNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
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

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

			System.out.print("Enter Schedule ID : ");

			String scheduleId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateScheduleId(scheduleId)) {

				throw new InvalidDataException("Invalid Schedule ID.");

			}

			Schedule schedule = scheduleDAO.getScheduleById(scheduleId);

			if (schedule == null) {

				throw new ScheduleNotFoundException("Schedule not found.");

			}

			if (schedule.getScheduleStatus() == ScheduleStatus.CANCELLED) {

				throw new OperationFailedException("Schedule is already cancelled.");

			}

			int rows = scheduleDAO.cancelSchedule(scheduleId);

			if (rows <= 0) {

				throw new OperationFailedException("Unable to Cancel Schedule.");

			}

			session.commit();

			System.out.println("\nSchedule Cancelled Successfully.");

		} catch (Exception exception) {

			System.out.println(exception.getMessage());

		} finally {

			if (session != null) {

				session.close();

			}

		}

	}

	public void assignVesselToSchedule() {

		SqlSession session = null;

		try {

			session = MyBatisUtil.getSqlSessionFactory().openSession();

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

			VesselDAO vesselDAO = session.getMapper(VesselDAO.class);

			System.out.println("\n========== ASSIGN VESSEL TO SCHEDULE ==========\n");

			/*
			 * ============================ SCHEDULE VALIDATION ============================
			 */

			System.out.print("Enter Schedule ID : ");

			String scheduleId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateScheduleId(scheduleId)) {

				throw new InvalidDataException("Invalid Schedule ID.");

			}

			Schedule schedule = scheduleDAO.getScheduleById(scheduleId);

			if (schedule == null) {

				throw new ScheduleNotFoundException("Schedule not found.");

			}

			if (schedule.getScheduleStatus() != ScheduleStatus.SCHEDULED) {

				throw new OperationFailedException("Vessel can only be assigned to a Scheduled Schedule.");

			}

			if (schedule.getVessel() != null) {

				throw new OperationFailedException("A Vessel is already assigned to this Schedule.");

			}

			if (schedule.getFromPort() == null || schedule.getToPort() == null) {

				throw new OperationFailedException("From Port and To Port must be assigned to the Schedule.");

			}

			/*
			 * ============================ DISPLAY ELIGIBLE VESSELS
			 * ============================
			 */

			List<Vessel> vesselList = vesselDAO.getAvailableVessels();

			if (vesselList == null || vesselList.isEmpty()) {

				throw new OperationFailedException("No Docked Container Ships are currently available.");

			}

			if (schedule.getFromPort().getPortCountry() == null ||
			        schedule.getFromPort()
			                .getPortCountry()
			                .trim()
			                .isEmpty()) {

			    throw new OperationFailedException(
			            "Departure Port country information is unavailable."
			    );
			}

			String departureCountry =
			        schedule.getFromPort()
			                .getPortCountry()
			                .trim()
			                .toUpperCase();

			System.out.println("\n========== ELIGIBLE VESSELS ==========\n");

			System.out.printf("%-10s %-25s %-18s %-20s %-15s%n", "ID", "NAME", "TYPE", "FLAG", "CAPACITY");

			System.out.println("--------------------------------------------------------------------------------");

			boolean eligibleVesselFound = false;

			for (Vessel vessel : vesselList) {

				String vesselFlag = vessel.getVesselFlag().trim().toUpperCase();

				if (vesselFlag.equals(departureCountry)) {

					System.out.printf("%-10s %-25s %-18s %-20s %-15.2f%n", vessel.getAssetId(), vessel.getAssetName(),
							vessel.getVesselType(), vessel.getVesselFlag(), vessel.getVesselCapacity());

					eligibleVesselFound = true;

				}

			}

			if (!eligibleVesselFound) {

				throw new OperationFailedException("No eligible Vessel is available at the Departure Port.");

			}

			/*
			 * ============================ VESSEL SELECTION ============================
			 */

			System.out.print("\nEnter Vessel ID : ");

			String vesselId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateVesselId(vesselId)) {

				throw new InvalidDataException("Invalid Vessel ID.");

			}

			Vessel vessel = vesselDAO.getVesselById(vesselId);

			if (vessel == null) {

				throw new VesselNotFoundException("Vessel not found.");

			}

			/*
			 * ============================ VESSEL BUSINESS VALIDATION
			 * ============================
			 */

			if (vessel.getVesselStatus() != VesselStatus.DOCKED) {

				throw new OperationFailedException("Selected Vessel is not Docked.");

			}

			if (vessel.getVesselType() != VesselType.CONTAINERSHIP) {

				throw new OperationFailedException("Selected Vessel is not a Container Ship.");

			}

			if (!vessel.getVesselFlag().trim().equalsIgnoreCase(departureCountry)) {

				throw new OperationFailedException("Selected Vessel is not available at the Departure Port.");

			}

			/*
			 * ============================ ASSIGN VESSEL ============================
			 */

			int rows = scheduleDAO.assignVesselToSchedule(scheduleId, vesselId);

			if (rows <= 0) {

				throw new OperationFailedException("Unable to Assign Vessel to Schedule.");

			}

			/*
			 * ============================ ASSIGN BERTH AUTOMATICALLY
			 * ============================
			 */

			assignBerthToSchedule(session, schedule, vessel);

			session.commit();

			System.out.println("\nVessel Assigned to Schedule Successfully.");

		} catch (InvalidDataException | ScheduleNotFoundException | VesselNotFoundException
				| OperationFailedException exception) {

			if (session != null) {

				session.rollback();

			}

			System.out.println(exception.getMessage());

		} finally {

			if (session != null) {

				session.close();

			}

		}

	}

	private void assignBerthToSchedule(SqlSession session, Schedule schedule, Vessel vessel)
			throws OperationFailedException {

		BerthDAO berthDAO = session.getMapper(BerthDAO.class);

		ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

		String portId = schedule.getFromPort().getFacilityId();

		List<Berth> berthList = berthDAO.getAvailableBerthsByPort(portId);

		if (berthList == null || berthList.isEmpty()) {

			throw new OperationFailedException("No Available Berth at the Departure Port.");

		}

		Berth selectedBerth = null;

		for (Berth berth : berthList) {

			boolean conflict = scheduleDAO.hasBerthScheduleConflict(berth.getFacilityId(),
					schedule.getDepartureDateTime(), schedule.getArrivalDateTime());

			if (!conflict) {

				selectedBerth = berth;

				break;

			}

		}

		if (selectedBerth == null) {

			throw new OperationFailedException("No Berth is available for the selected Schedule dates.");

		}

		int scheduleRows = scheduleDAO.assignBerthToSchedule(schedule.getScheduleId(), selectedBerth.getFacilityId());

		if (scheduleRows <= 0) {

			throw new OperationFailedException("Unable to Assign Berth to Schedule.");

		}

		int berthRows = berthDAO.occupyBerth(selectedBerth.getFacilityId());

		if (berthRows <= 0) {

			throw new OperationFailedException("Unable to Occupy Berth.");

		}

	}

	@Override
	public void viewEntityById() {

		SqlSession session = null;

		try {

			session = MyBatisUtil.getSqlSessionFactory().openSession();

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

			System.out.print("Enter Schedule ID : ");

			String scheduleId = scanner.nextLine().trim().toUpperCase();

			if (!ValidationClass.validateScheduleId(scheduleId)) {

				throw new InvalidDataException("Invalid Schedule ID.");

			}

			Schedule schedule = scheduleDAO.getScheduleById(scheduleId);

			if (schedule == null) {

				throw new ScheduleNotFoundException("Schedule not found.");

			}

			System.out.println("\n========== SCHEDULE DETAILS ==========");

			System.out.println(schedule);

		} catch (Exception exception) {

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

			ScheduleDAO scheduleDAO = session.getMapper(ScheduleDAO.class);

			List<Schedule> schedules = scheduleDAO.getAllSchedules();

			if (schedules == null || schedules.isEmpty()) {

				System.out.println("\nNo Schedules Found.");

				return;

			}

			System.out.println("\n========== ALL SCHEDULES ==========");

			System.out.println(
					"\n========================================================================================================================");
			System.out.printf("%-10s %-20s %-20s %-15s %-12s %-12s%n", "ID", "DEPARTURE", "ARRIVAL", "STATUS", "VESSEL",
					"BERTH");
			System.out.println(
					"========================================================================================================================");

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

			for (Schedule schedule : schedules) {

				System.out.printf("%-10s %-20s %-20s %-15s %-12s %-12s%n",

						schedule.getScheduleId(),

						schedule.getDepartureDateTime() != null ? schedule.getDepartureDateTime().format(formatter)
								: "N/A",

						schedule.getArrivalDateTime() != null ? schedule.getArrivalDateTime().format(formatter) : "N/A",

						schedule.getScheduleStatus(),

						schedule.getVessel() != null ? schedule.getVessel().getAssetId() : "N/A",

						schedule.getBerth() != null ? schedule.getBerth().getFacilityId() : "N/A");

			}

			System.out.println(
					"========================================================================================================================");

		} catch (Exception exception) {

			System.out.println(exception.getMessage());

		} finally {

			if (session != null) {

				session.close();

			}

		}

	}

}
//     static ArrayList<Schedule> scheduleList =
//            new ArrayList<>();
//    ValidationClass regex =
//            new ValidationClass();
//
//    Scanner scanner =
//            new Scanner(System.in);
//    static {
//
//        Schedule sch1 = new Schedule();
//        sch1.setScheduleId("SCH001");
//        sch1.setArrivalDate(LocalDate.of(2026,7,28));
//        sch1.setDepartureDate(LocalDate.of(2026,7,29));
//        sch1.setScheduleStatus("SCHEDULED");
//
//        Schedule sch2 = new Schedule();
//        sch2.setScheduleId("SCH002");
//        sch2.setArrivalDate(LocalDate.of(2026,8,1));
//        sch2.setDepartureDate(LocalDate.of(2026,8,2));
//        sch2.setScheduleStatus("ARRIVED");
//
//        Schedule sch3 = new Schedule();
//        sch3.setScheduleId("SCH003");
//        sch3.setArrivalDate(LocalDate.of(2026,8,5));
//        sch3.setDepartureDate(LocalDate.of(2026,8,6));
//        sch3.setScheduleStatus("DELAYED");
//
//        Schedule sch4 = new Schedule();
//        sch4.setScheduleId("SCH004");
//        sch4.setArrivalDate(LocalDate.of(2026,8,10));
//        sch4.setDepartureDate(LocalDate.of(2026,8,12));
//        sch4.setScheduleStatus("DEPARTED");
//
//        Schedule sch5 = new Schedule();
//        sch5.setScheduleId("SCH005");
//        sch5.setArrivalDate(LocalDate.of(2026,8,15));
//        sch5.setDepartureDate(LocalDate.of(2026,8,17));
//        sch5.setScheduleStatus("SCHEDULED");
//
//        scheduleList.add(sch1);
//        scheduleList.add(sch2);
//        scheduleList.add(sch3);
//        scheduleList.add(sch4);
//        scheduleList.add(sch5);
//    }
//
//    public static ArrayList<Schedule> getScheduleList() {
//
//        return scheduleList;
//    }
//    @Override
//
//    public void updateStatus() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Schedule Id : "
//        );
//
//        try {
//
//            String scheduleId =
//                    scanner.nextLine().toUpperCase();
//
//            if(!regex.validateScheduleId(scheduleId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Schedule Id. Format : SCH001"
//                );
//            }
//
//            Schedule schedule =
//                    scheduleList.stream()
//                            .filter(
//                                    currentSchedule ->
//                                            currentSchedule.getScheduleId()
//                                                    .equalsIgnoreCase(
//                                                            scheduleId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(schedule == null) {
//
//                System.out.println(
//                        "Schedule Not Found"
//                );
//
//                return;
//            }
//
//            System.out.print(
//                    "Enter New Status : SCHEDULED\n" +
//                            "DOCKED\n" +
//                            "DEPARTED\n" +
//                            "DELAYED "
//            );
//
//            String status =
//                    scanner.nextLine().toUpperCase();
//
//            schedule.setScheduleStatus(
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
//     public void scheduleArrival() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Schedule Id : "
//        );
//
//        try {
//
//            String scheduleId =
//                    scanner.nextLine().toUpperCase();
//
//            if(!regex.validateScheduleId(scheduleId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Schedule Id. Format : SCH001"
//                );
//            }
//
//            Schedule schedule =
//                    scheduleList.stream()
//                            .filter(
//                                    currentSchedule ->
//                                            currentSchedule.getScheduleId()
//                                                    .equalsIgnoreCase(
//                                                            scheduleId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(schedule == null) {
//
//                System.out.println(
//                        "Schedule Not Found"
//                );
//
//                return;
//            }
//
//            System.out.print(
//                    "Enter Arrival Date (yyyy-MM-dd) : "
//            );
//
//            LocalDate arrivalDate =
//                    LocalDate.parse(
//                            scanner.nextLine()
//                    );
//
//            schedule.setArrivalDate(
//                    arrivalDate
//            );
//
//            System.out.println(
//                    "Arrival Updated Successfully"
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
//    public void scheduleDeparture() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Schedule Id : "
//        );
//
//        try {
//
//            String scheduleId =
//                    scanner.nextLine().toUpperCase();
//
//            if(!regex.validateScheduleId(scheduleId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Schedule Id. Format : SCH001"
//                );
//            }
//
//            Schedule schedule =
//                    scheduleList.stream()
//                            .filter(
//                                    currentSchedule ->
//                                            currentSchedule.getScheduleId()
//                                                    .equalsIgnoreCase(
//                                                            scheduleId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(schedule == null) {
//
//                System.out.println(
//                        "Schedule Not Found"
//                );
//
//                return;
//            }
//
//            System.out.print(
//                    "Enter Departure Date (yyyy-MM-dd) : "
//            );
//
//            LocalDate departureDate =
//                    LocalDate.parse(
//                            scanner.nextLine()
//                    );
//
//            schedule.setDepartureDate(
//                    departureDate
//            );
//
//            System.out.println(
//                    "Departure Updated Successfully"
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
//    public void createSchedule() {
//
//        try {
//
//
//
//            System.out.print(
//                    "Enter Schedule Id : "
//            );
//
//            String scheduleId =
//                    scanner.nextLine().toUpperCase();
//
//            if (!regex.validateScheduleId(scheduleId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Schedule Id. Format : SCH001"
//                );
//            }
//
//            System.out.print(
//                    "Enter Arrival Date (yyyy-MM-dd) : "
//            );
//
//            LocalDate arrivalDate =
//                    LocalDate.parse(
//                            scanner.nextLine()
//                    );
//
//            System.out.print(
//                    "Enter Departure Date (yyyy-MM-dd) : "
//            );
//
//            LocalDate departureDate =
//                    LocalDate.parse(
//                            scanner.nextLine()
//                    );
//
//            if (departureDate.isBefore(arrivalDate)) {
//
//                System.out.println(
//                        "Departure Date Cannot Be Before Arrival Date"
//                );
//
//                return;
//            }
//
//            Schedule schedule =
//                    new Schedule();
//
//            schedule.setScheduleId(
//                    scheduleId
//            );
//
//            schedule.setArrivalDate(
//                    arrivalDate
//            );
//
//            schedule.setDepartureDate(
//                    departureDate
//            );
//
//            schedule.setScheduleStatus(
//                    "SCHEDULED"
//            );
//
//            scheduleList.add(schedule);
//
//            System.out.println(
//                    "Schedule Created Successfully"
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
//     public void findScheduleById() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Schedule Id : "
//        );
//
//        try {
//
//            String scheduleId =
//                    scanner.nextLine().toUpperCase();
//
//            if(!regex.validateScheduleId(scheduleId)) {
//
//                throw new InvalidDataException(
//                        "Invalid Schedule Id. Format : SCH001"
//                );
//            }
//
//            Optional<Schedule> schedule =
//                    scheduleList.stream()
//                            .filter(
//                                    currentSchedule ->
//                                            currentSchedule.getScheduleId()
//                                                    .equalsIgnoreCase(
//                                                            scheduleId
//                                                    )
//                            )
//                            .findFirst();
//
//            if(schedule.isPresent()) {
//
//                System.out.println(
//                        schedule.get()
//                );
//            }
//            else {
//
//                System.out.println(
//                        "Schedule Not Found"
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
//    public void checkScheduleConflict() {
//
//        System.out.print(
//                "Enter Arrival Date (yyyy-MM-dd) : "
//        );
//
//        LocalDate arrivalDate =
//                LocalDate.parse(
//                        scanner.next()
//                );
//
//        boolean conflictFound =
//                scheduleList.stream()
//                        .anyMatch(
//                                schedule ->
//                                        schedule.getArrivalDate()
//                                                .equals(arrivalDate)
//                        );
//
//        if (conflictFound) {
//
//            System.out.println(
//                    "Schedule Conflict Found"
//            );
//        }
//        else {
//
//            System.out.println(
//                    "No Conflict Found"
//            );
//        }
//    }
//    //advance requirement
//    public void adjustScheduleByWeather() {
//
//        scanner.nextLine();
//
//        System.out.print(
//                "Enter Weather Condition : STORM\n" +
//                        "RAIN\n" +
//                        "NORMAL"
//        );
//
//        String weather =
//                scanner.nextLine().toUpperCase();
//
//        switch (weather.toUpperCase()) {
//
//            case "STORM":
//
//                scheduleList.forEach(
//                        schedule ->
//                                schedule.setScheduleStatus(
//                                        "DELAYED"
//                                )
//                );
//
//                System.out.println(
//                        "All Schedules Delayed Due To Storm"
//                );
//
//                break;
//
//            case "RAIN":
//
//                scheduleList.forEach(
//                        schedule ->
//                                schedule.setScheduleStatus(
//                                        "DELAYED"
//                                )
//                );
//
//                System.out.println(
//                        "Schedules Delayed Due To Rain"
//                );
//
//                break;
//
//            case "NORMAL":
//
//                System.out.println(
//                        "Schedules Running Normally"
//                );
//
//                break;
//
//            default:
//
//                System.out.println(
//                        "Invalid Weather Condition"
//                );
//        }
//    }
//    public void scheduleAnalytics() {
//
//        int choice;
//
//        while(true){
//
//            System.out.println(
//                    "\n===== SCHEDULE ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Sort By Arrival Date"
//            );
//
//            System.out.println(
//                    "2. Earliest Arrival"
//            );
//
//            System.out.println(
//                    "3. Latest Departure"
//            );
//
//            System.out.println(
//                    "4. Delayed Schedules"
//            );
//
//            System.out.println(
//                    "0. Back"
//            );
//
//            choice = scanner.nextInt();
//
//            switch(choice) {
//
//                case 1:
//
//                    scheduleList.stream()
//                            .sorted(
//                                    Comparator.comparing(
//                                            Schedule::getArrivalDate
//                                    )
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 2:
//
//                    scheduleList.stream()
//                            .min(
//                                    Comparator.comparing(
//                                            Schedule::getArrivalDate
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
//                    scheduleList.stream()
//                            .max(
//                                    Comparator.comparing(
//                                            Schedule::getDepartureDate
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
//                    scheduleList.stream()
//                            .filter(
//                                    schedule ->
//                                            schedule.getScheduleStatus()
//                                                    .equalsIgnoreCase(
//                                                            "DELAYED"
//                                                    )
//                            )
//                            .forEach(
//                                    System.out::println
//                            );
//
//                    break;
//
//                case 0:
//                    return;
//
//                default:
//                    System.out.println(
//                            "Invalid Choice"
//                    );
//            }
//
//        }
//        //        5. Sort vessels by arrival time
////
////        22. Earliest arriving vessel
////
////        23. Latest departing vessel
////
////        24. Find delayed vessels
//    }
//
//
