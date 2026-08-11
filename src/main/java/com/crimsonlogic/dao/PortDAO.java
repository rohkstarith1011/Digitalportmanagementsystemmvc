package com.crimsonlogic.dao;


import com.crimsonlogic.model.implementationclasses.portfacility.Port;

import java.util.List;

public interface PortDAO {

    Port getPortById(String portId);

    Port getPortByName(String portName);

    List<Port> getAllPorts();

}
