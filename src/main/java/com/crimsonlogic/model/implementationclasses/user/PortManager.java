package com.crimsonlogic.model.implementationclasses.user;

import com.crimsonlogic.model.abstractclasses.User;
import com.crimsonlogic.model.enums.PortManagerStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;



public class PortManager extends User {

    // HAS-A Relationship: One PortManager manages one Port
    private Port managedPort;
    private PortManagerStatus portManagerStatus;
    public PortManager(String userId,
                       String userName,
                       String userEmail,
                       String userPhNo,
                       String password,
                       Port managedPort,
                       PortManagerStatus portManagerStatus) {

        super(userId, userName, userEmail, userPhNo, password);

        this.managedPort = managedPort;
        this.portManagerStatus=portManagerStatus;
    }


    public PortManager() {
    }

    public Port getManagedPort() {
        return managedPort;
    }

    public void setManagedPort(Port managedPort) {
        this.managedPort = managedPort;
    }
    
    
    public PortManagerStatus getPortManagerStatus() {
		return portManagerStatus;
	}


	public void setPortManagerStatus(PortManagerStatus portManagerStatus) {
		this.portManagerStatus = portManagerStatus;
	}


	@Override
    public String toString() {
        return "PortManager{" +
                super.toString() +
                ", managedPort=" +
                (managedPort != null ? managedPort.getFacilityName() : "Not Assigned") +
                '}';
    }



}
