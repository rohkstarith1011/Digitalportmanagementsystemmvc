package com.crimsonlogic.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.implementationclasses.transportasset.Container;

public interface ContainerDAO {

	int addContainer(Container container);

	int updateContainer(Container container);

	int deleteContainer(String containerId);

	int assignYard(
		    @Param("containerId") String containerId,
		    @Param("yardId") String yardId
		);

		int assignVessel(
		    @Param("containerId") String containerId,
		    @Param("vesselId") String vesselId
		);
		
		String getShipmentIdByContainerId(String containerId);

	Container getContainerById(String containerId);

	Container getContainerByName(String containerName);

	List<Container> getAllContainers();
	
	int loadContainer(Container container);
	
	List<String> getShipmentIdsByContainerId(
	        @Param("containerId") String containerId
	);
	
	
}
