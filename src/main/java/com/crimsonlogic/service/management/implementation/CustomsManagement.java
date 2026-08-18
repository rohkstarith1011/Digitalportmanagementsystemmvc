package com.crimsonlogic.service.management.implementation;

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