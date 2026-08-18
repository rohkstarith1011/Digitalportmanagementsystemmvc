package com.crimsonlogic.service.management.implementation;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.ContainerDAO;
import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.exception.ContainerNotFoundException;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.PortNotFoundException;
import com.crimsonlogic.exception.YardNotFoundException;
import com.crimsonlogic.model.enums.ContainerType;
import com.crimsonlogic.model.enums.YardStatus;
import com.crimsonlogic.model.enums.YardType;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.IYardManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.ValidationClass;

public class YardManagement implements Manageable,IYardManagement {

	@Override
	public void assignContainerToYard(String containerId, String portId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeContainerFromYard(String containerId) {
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