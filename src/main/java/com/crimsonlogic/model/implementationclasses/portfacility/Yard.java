package com.crimsonlogic.model.implementationclasses.portfacility;

import com.crimsonlogic.model.abstractclasses.PortFacility;
import com.crimsonlogic.model.enums.YardStatus;
import com.crimsonlogic.model.enums.YardType;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;

import java.util.ArrayList;
import java.util.List;

public class Yard extends PortFacility {

    private double yardTotalCapacity;
    private YardType yardType;
    private YardStatus yardStatus;

    // HAS-A Relationships:
    // One Yard belongs to one Port.
    private Port port;

    // One Yard stores multiple Containers.
    private List<Container> containers;

    // One Yard is assigned multiple YardOperators.
    private List<YardOperator> yardOperators;

    public Yard() {

        this.containers = new ArrayList<>();
        this.yardOperators = new ArrayList<>();

    }

    public Yard(String facilityId,
                String facilityName,
                String facilityLocation,
                double yardTotalCapacity,
                YardType yardType,
                YardStatus yardStatus,
                Port port) {

        super(facilityId, facilityName, facilityLocation);

        this.yardTotalCapacity = yardTotalCapacity;
        this.yardType = yardType;
        this.yardStatus = yardStatus;
        this.port = port;

        this.containers = new ArrayList<>();
        this.yardOperators = new ArrayList<>();

    }

    public double getYardTotalCapacity() {
        return yardTotalCapacity;
    }

    public void setYardTotalCapacity(double yardTotalCapacity) {
        this.yardTotalCapacity = yardTotalCapacity;
    }

    public YardType getYardType() {
        return yardType;
    }

    public void setYardType(YardType yardType) {
        this.yardType = yardType;
    }

    public YardStatus getYardStatus() {
        return yardStatus;
    }

    public void setYardStatus(YardStatus yardStatus) {
        this.yardStatus = yardStatus;
    }

    public Port getPort() {
        return port;
    }

    public void setPort(Port port) {
        this.port = port;
    }

    public List<Container> getContainers() {
        return containers;
    }

    public void setContainers(List<Container> containers) {
        this.containers = containers;
    }

    public List<YardOperator> getYardOperators() {
        return yardOperators;
    }

    public void setYardOperators(List<YardOperator> yardOperators) {
        this.yardOperators = yardOperators;
    }

    public void addContainer(Container container) {
        containers.add(container);
    }

    public void removeContainer(Container container) {
        containers.remove(container);
    }

    public void addYardOperator(YardOperator yardOperator) {
        yardOperators.add(yardOperator);
    }

    public void removeYardOperator(YardOperator yardOperator) {
        yardOperators.remove(yardOperator);
    }

    @Override
    public String toString() {

        return "Yard{" +
                super.toString() +
                "\nTotal Capacity = " + yardTotalCapacity +
                "\nYard Type = " + yardType +
                "\nStatus = " + yardStatus +
                "\nPort = " + (port != null ? port.getFacilityName() : "Not Assigned") +
                "\nContainers = " + containers.size() +
                "\nAssigned Operators = " + yardOperators.size() +
                '}';

    }

}