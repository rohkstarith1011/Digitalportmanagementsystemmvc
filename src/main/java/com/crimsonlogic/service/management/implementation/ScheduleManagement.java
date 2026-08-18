package com.crimsonlogic.service.management.implementation;

import com.crimsonlogic.dao.BerthDAO;
import com.crimsonlogic.dao.CargoDAO;
import com.crimsonlogic.dao.ContainerDAO;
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
import com.crimsonlogic.model.enums.CargoStatus;
import com.crimsonlogic.model.enums.ContainerStatus;
import com.crimsonlogic.model.enums.NotificationType;
import com.crimsonlogic.model.enums.ScheduleStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.enums.VesselStatus;
import com.crimsonlogic.model.enums.VesselType;
import com.crimsonlogic.model.implementationclasses.portfacility.Berth;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.IScheduleManagement;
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
public class ScheduleManagement implements Manageable,IScheduleManagement {

	@Override
	public void assignVesselToSchedule() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object createEntity(Object entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object updateEntity(Object entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteEntity(Object id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object viewEntityById(Object id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List viewAllEntities() {
		// TODO Auto-generated method stub
		return null;
	}
}