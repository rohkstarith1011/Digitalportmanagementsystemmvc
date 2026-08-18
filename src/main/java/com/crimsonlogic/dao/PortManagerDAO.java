package com.crimsonlogic.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.enums.PortManagerStatus;
import com.crimsonlogic.model.implementationclasses.user.PortManager;

public interface PortManagerDAO {
	int addPortManager(PortManager portManager);

	int updatePortManager(PortManager portManager);

	int deletePortManager(
	        @Param("portManagerId") String portManagerId,
	        @Param("portManagerStatus") PortManagerStatus portManagerStatus
	);
	PortManager getPortManagerById(String portManagerId);

	PortManager getPortManagerByName(String portManagerName);

	List<PortManager> getAllPortManagers();

	PortManager authenticate(PortManager portManager);
	
	PortManager getPortManagerByEmail(String userEmail);
	
	PortManager getActivePortManagerByPortId(String portId);
}
