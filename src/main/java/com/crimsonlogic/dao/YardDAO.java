package com.crimsonlogic.dao;

import com.crimsonlogic.model.enums.YardStatus;
import com.crimsonlogic.model.enums.YardType;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;

import java.util.List;

import org.apache.ibatis.annotations.Param;

public interface YardDAO {
	
	int addYard(Yard yard);

	int updateYard(Yard yard);

	int deleteYard(String yardId);

	double getUsedCapacity(String yardId);
	
    Yard getYardById(String yardId);

    Yard getYardByName(String yardName);

    int assignContainerToYard(
            String yardId,
            String containerId
    );

    int removeContainerFromYard(
            @Param("containerId") String containerId,
            @Param("yardId") String yardId
    );
    
    int getUsedContainerCount(String yardId);
    
    List<Yard> getAllYards();

    List<Yard> getYardsByStatus(YardStatus yardStatus);

    List<Yard> getYardsByType(YardType yardType);
    
    List<Yard> getAvailableYardsByPortAndType(
    		@Param("portId") String portId,
            @Param("yardType") YardType yardType
    );
    
}