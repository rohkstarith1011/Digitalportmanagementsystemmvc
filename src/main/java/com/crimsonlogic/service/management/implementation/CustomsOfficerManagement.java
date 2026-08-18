package com.crimsonlogic.service.management.implementation;

import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.CustomsOfficerDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.enums.CustomsOfficerStatus;
import com.crimsonlogic.model.enums.InspectionZone;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
import com.crimsonlogic.service.interfaces.Manageable;
import com.crimsonlogic.service.management.interfaces.ICustomsOfficerManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;
import com.crimsonlogic.utility.PasswordUtil;
import com.crimsonlogic.utility.ValidationClass;

public class CustomsOfficerManagement implements Manageable, ICustomsOfficerManagement {

	@Override
	public void reAssignInspectionZone() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateEntity(CustomsOfficer loggedInCustomsOfficer) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewEntityById(CustomsOfficer loggedInCustomsOfficer) {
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