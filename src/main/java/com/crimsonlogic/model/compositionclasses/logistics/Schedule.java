package com.crimsonlogic.model.compositionclasses.logistics;

import com.crimsonlogic.model.enums.ScheduleStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Berth;
import com.crimsonlogic.model.implementationclasses.portfacility.Port;
import com.crimsonlogic.model.implementationclasses.transportasset.Vessel;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Schedule {
    private String scheduleId;
    private LocalDateTime arrivalDateTime;
    private LocalDateTime departureDateTime;
    private ScheduleStatus scheduleStatus;

    // HAS-A Relationships:
// One Schedule is assigned to one Vessel.
// One Schedule is allocated to one Berth.
// One Schedule manages multiple Shipments.
    private Vessel vessel;
    private Berth berth;
    private List<Shipment> shipments;
    private Port fromPort;
    private Port toPort;
    public Schedule() {
        this.shipments=new ArrayList<>();
    }

    public Schedule(String scheduleId, LocalDateTime arrivalDateTime, LocalDateTime departureDateTime, ScheduleStatus scheduleStatus, Vessel vessel, Berth berth) {
        this.scheduleId = scheduleId;
        this.arrivalDateTime = arrivalDateTime;
        this.departureDateTime = departureDateTime;
        this.scheduleStatus = scheduleStatus;
        this.vessel = vessel;
        this.berth = berth;
        this.shipments=new ArrayList<>();
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(LocalDateTime departureDateTime) {
        this.departureDateTime = departureDateTime;
    }

    public ScheduleStatus getScheduleStatus() {
        return scheduleStatus;
    }
    
    

    public Port getFromPort() {
		return fromPort;
	}

	public void setFromPort(Port fromPort) {
		this.fromPort = fromPort;
	}

	public Port getToPort() {
		return toPort;
	}

	public void setToPort(Port toPort) {
		this.toPort = toPort;
	}

	public void setScheduleStatus(ScheduleStatus scheduleStatus) {
        this.scheduleStatus = scheduleStatus;
    }
    public List<Shipment> getShipments() {
        return shipments;
    }

    public void setShipments(List<Shipment> shipments) {
        this.shipments = shipments;
    }
    public void addShipment(Shipment shipment) {
        shipments.add(shipment);
    }

    public void removeShipment(Shipment shipment) {
        shipments.remove(shipment);
    }
    public Vessel getVessel() {
        return vessel;
    }

    public void setVessel(Vessel vessel) {
        this.vessel = vessel;
    }

    public Berth getBerth() {
        return berth;
    }

    public void setBerth(Berth berth) {
        this.berth = berth;
    }



    @Override
    public String toString() {
        return "Schedule{" +
                "\nSchedule ID = " + scheduleId +
                "\nArrival = " + arrivalDateTime +
                "\nDeparture = " + departureDateTime +
                "\nStatus = " + scheduleStatus +
                "\nVessel = " +
                (vessel != null ? vessel.getAssetName() : "Not Assigned") +
                "\nBerth = " +
                (berth != null ? berth.getFacilityName() : "Not Assigned") +
                "\nShipment Count = " +
                (shipments != null ? shipments.size() : 0) +
                '}';
    }

}
