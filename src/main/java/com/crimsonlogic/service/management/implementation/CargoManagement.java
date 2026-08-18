package com.crimsonlogic.service.management.implementation;

import com.crimsonlogic.dao.CargoDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.exception.CargoNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.CargoStatus;
import com.crimsonlogic.model.enums.CargoType;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.ICargoManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.util.*;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;

public class CargoManagement implements Manageable,ICargoManagement {

	@Override
	public Cargo createEntity(Customer customer) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void viewCustomsClearedCargos() {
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