package com.crimsonlogic.service.operations;

import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.ScheduleDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.ScheduleNotFoundException;
import com.crimsonlogic.exception.ShipmentNotFoundException;
import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.ScheduleStatus;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class PortManagerOperations {
	private static Scanner scanner = new Scanner(System.in);
	public void assignScheduleToShipment() {

	    SqlSession session = null;

	    try {

	        session =
	                MyBatisUtil.getSqlSessionFactory().openSession();

	        ShipmentDAO shipmentDAO =
	                session.getMapper(ShipmentDAO.class);

	        ScheduleDAO scheduleDAO =
	                session.getMapper(ScheduleDAO.class);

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

	        if (shipment.getSchedule() != null) {

	            throw new OperationFailedException(
	                    "Schedule already assigned."
	            );

	        }

	        System.out.print("Enter Schedule ID : ");

	        String scheduleId =
	                scanner.nextLine().trim().toUpperCase();

	        if (!ValidationClass.validateScheduleId(scheduleId)) {

	            throw new InvalidDataException(
	                    "Invalid Schedule ID."
	            );

	        }

	        Schedule schedule =
	                scheduleDAO.getScheduleById(scheduleId);

	        if (schedule == null) {

	            throw new ScheduleNotFoundException(
	                    "Schedule not found."
	            );

	        }

	        if (schedule.getScheduleStatus()
	                == ScheduleStatus.CANCELLED) {

	            throw new OperationFailedException(
	                    "Cancelled Schedule cannot be assigned."
	            );

	        }

	        shipment.setSchedule(schedule);

	        int rows =
	                shipmentDAO.assignScheduleToShipment(
	                        shipment
	                );

	        if (rows <= 0) {

	            throw new OperationFailedException(
	                    "Unable to Assign Schedule."
	            );

	        }

	        session.commit();

	        System.out.println(
	                "\nSchedule Assigned Successfully."
	        );

	    } catch (Exception exception) {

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
}
