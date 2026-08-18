package com.crimsonlogic.dao;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;

public interface ScheduleDAO {

	int addSchedule(Schedule schedule);

	int updateSchedule(Schedule schedule);

	int cancelSchedule(String scheduleId);
	
	int assignScheduleToShipment(Shipment shipment);

	Schedule getScheduleById(String scheduleId);

	List<Schedule> getAllSchedules();
	int assignVesselToSchedule(
	        @Param("scheduleId") String scheduleId,
	        @Param("vesselId") String vesselId
	);

	int assignBerthToSchedule(
	        @Param("scheduleId") String scheduleId,
	        @Param("berthId") String berthId
	);
	
	boolean hasBerthScheduleConflict(
	        @Param("berthId") String berthId,
	        @Param("departureDate") LocalDateTime departureDate,
	        @Param("arrivalDate") LocalDateTime arrivalDate
	);
	String getVesselIdByScheduleId(
	        @Param("scheduleId") String scheduleId
	);
	
//	List<Schedule> getSchedulesByStatusAndPort(
//		    @Param("status") String status,
//		    @Param("portId") String portId
//		);

}
