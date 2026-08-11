package com.crimsonlogic.dao;

import java.util.List;

import com.crimsonlogic.model.enums.PortManagerStatus;
import com.crimsonlogic.model.implementationclasses.user.PortManager;

public interface PortManagerDAO {
	int addPortManager(PortManager portManager);

	int updatePortManager(PortManager portManager);

	int deletePortManager(PortManagerStatus portManagerStatus);

	PortManager getPortManagerById(String portManagerId);

	PortManager getPortManagerByName(String portManagerName);

	List<PortManager> getAllPortManagers();

	PortManager authenticate(PortManager portManager);

}
