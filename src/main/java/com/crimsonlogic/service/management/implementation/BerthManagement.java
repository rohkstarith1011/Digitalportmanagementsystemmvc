package com.crimsonlogic.service.management.implementation;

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
