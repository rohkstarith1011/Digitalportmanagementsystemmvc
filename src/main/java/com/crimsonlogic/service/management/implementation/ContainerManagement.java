package com.crimsonlogic.service.management.implementation;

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
import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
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
import com.crimsonlogic.service.management.interfaces.IContainerManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;
import com.crimsonlogic.dao.NotificationDAO;
import com.crimsonlogic.dao.ScheduleDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.model.compositionclasses.administration.Notification;
import com.crimsonlogic.model.enums.NotificationStatus;
import com.crimsonlogic.model.enums.NotificationType;
import com.crimsonlogic.model.enums.ScheduleStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;

public class ContainerManagement implements Manageable, IContainerManagement {

	@Override
	public void assignCargo() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeCargo() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void assignYard() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void assignVessel() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewAvailableContainers() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isContainerCompatible(CargoType cargoType, ContainerType containerType) {
		// TODO Auto-generated method stub
		return false;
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
