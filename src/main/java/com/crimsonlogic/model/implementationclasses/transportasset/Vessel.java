package com.crimsonlogic.model.implementationclasses.transportasset;

import com.crimsonlogic.model.abstractclasses.TransportAsset;
import com.crimsonlogic.model.compositionclasses.logistics.Schedule;
import com.crimsonlogic.model.enums.VesselStatus;
import com.crimsonlogic.model.enums.VesselType;

import java.util.ArrayList;
import java.util.List;


public class Vessel extends TransportAsset {
    private VesselType vesselType;
    private String vesselFlag;
    private double vesselCapacity;
    private VesselStatus vesselStatus;

    // HAS-A Relationships:
// One Vessel is assigned multiple Schedules.
// One Vessel carries multiple Containers.
    private List<Schedule> schedules;
    private List<Container> containers;

    public Vessel() {
        this.schedules=new ArrayList<>();
        this.containers=new ArrayList<>();
    }

    public Vessel(String assetId, String assetName, VesselType vesselType, String vesselFlag, double vesselCapacity, VesselStatus vesselStatus) {
        super(assetId, assetName);
        this.vesselType = vesselType;
        this.vesselFlag = vesselFlag;
        this.vesselCapacity = vesselCapacity;
        this.vesselStatus = vesselStatus;
        this.schedules=new ArrayList<>();
        this.containers=new ArrayList<>();
    }

    public VesselType getVesselType() {
        return vesselType;
    }

    public void setVesselType(VesselType vesselType) {
        this.vesselType = vesselType;
    }

    public VesselStatus getVesselStatus() {
        return vesselStatus;
    }

    public void setVesselStatus(VesselStatus vesselStatus) {
        this.vesselStatus = vesselStatus;
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }

    public List<Container> getContainers() {
        return containers;
    }

    public void setContainers(List<Container> containers) {
        this.containers = containers;
    }

    public String getVesselFlag() {
        return vesselFlag;
    }

    public void setVesselFlag(String vesselFlag) {
        this.vesselFlag = vesselFlag;
    }

    public double getVesselCapacity() {
        return vesselCapacity;
    }

    public void setVesselCapacity(double vesselCapacity) {
        this.vesselCapacity = vesselCapacity;
    }

    public void addSchedule(Schedule schedule) {
        schedules.add(schedule);
    }

    public void removeSchedule(Schedule schedule) {
        schedules.remove(schedule);
    }

    public void addContainer(Container container) {
        containers.add(container);
    }

    public void removeContainer(Container container) {
        containers.remove(container);
    }

    @Override
    public String toString() {
        return "Vessel{" +
                super.toString() +
                "\nType = " + vesselType +
                "\nFlag = " + vesselFlag +
                "\nCapacity = " + vesselCapacity +
                "\nStatus = " + vesselStatus +
                "\nSchedules = " + (schedules != null ? schedules.size() : 0) +
                "\nContainers = " + (containers != null ? containers.size() : 0) +
                '}';
    }
}
