package com.crimsonlogic.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;


	public interface VesselDAO {

	    /*
	     * CRUD
	     */

	    int addVessel(Vessel vessel);

	    int updateVessel(Vessel vessel);

	    int deleteVessel(String vesselId);

	    Vessel getVesselById(String vesselId);

	    Vessel getVesselByName(String vesselName);

	    List<Vessel> getAllVessels();

	    /*
	     * Business
	     */

	    int assignContainer(
	            @Param("vesselId") String vesselId,
	            @Param("containerId") String containerId
	    );
	    
	    List<Vessel> getAvailableVessels();

	}

