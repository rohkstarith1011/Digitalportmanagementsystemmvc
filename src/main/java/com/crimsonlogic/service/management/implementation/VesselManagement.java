package com.crimsonlogic.service.management.implementation;

import com.crimsonlogic.dao.VesselDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.VesselNotFoundException;
import com.crimsonlogic.model.enums.VesselStatus;
import com.crimsonlogic.model.enums.VesselType;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

public class VesselManagement implements Manageable {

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