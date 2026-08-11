package com.crimsonlogic.model.compositionclasses.logistics;

import com.crimsonlogic.model.enums.CargoStatus;
import com.crimsonlogic.model.enums.CargoType;
import com.crimsonlogic.model.implementationclasses.transportasset.Container;
import com.crimsonlogic.model.implementationclasses.user.Customer;

public class Cargo {
    private String cargoId;
    private String cargoName;
    private CargoType cargoType;
    private double cargoWeight;
    private String destination;
    private boolean hazardous;
    private CargoStatus cargoStatus;

    // HAS-A Relationships:
// One Cargo belongs to one Customer.
// One Cargo is stored in one Container.
// One Cargo belongs to one Shipment.
    private Customer customer;
    private Container container;
    private Shipment shipment;

    public Cargo() {
    }

    public Cargo(String cargoId, String cargoName, CargoType cargoType, double cargoWeight, String destination, boolean hazardous, CargoStatus cargoStatus, Customer customer, Container container, Shipment shipment) {
        this.cargoId = cargoId;
        this.cargoName = cargoName;
        this.cargoType = cargoType;
        this.cargoWeight = cargoWeight;
        this.destination = destination;
        this.hazardous = hazardous;
        this.cargoStatus = cargoStatus;
        this.shipment = shipment;
        this.customer = customer;
        this.container = container;
    }

    public String getCargoId() {
        return cargoId;
    }

    public void setCargoId(String cargoId) {
        this.cargoId = cargoId;
    }

    public String getCargoName() {
        return cargoName;
    }

    public void setCargoName(String cargoName) {
        this.cargoName = cargoName;
    }

    public CargoType getCargoType() {
        return cargoType;
    }

    public void setCargoType(CargoType cargoType) {
        this.cargoType = cargoType;
    }

    public double getCargoWeight() {
        return cargoWeight;
    }

    public void setCargoWeight(double cargoWeight) {
        this.cargoWeight = cargoWeight;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public boolean isHazardous() {
        return hazardous;
    }

    public void setHazardous(boolean hazardous) {
        this.hazardous = hazardous;
    }

    public CargoStatus getCargoStatus() {
        return cargoStatus;
    }

    public void setCargoStatus(CargoStatus cargoStatus) {
        this.cargoStatus = cargoStatus;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Container getContainer() {
        return container;
    }

    public void setContainer(Container container) {
        this.container = container;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    @Override
    public String toString() {
        return "Cargo{" +
                "\nCargo ID = " + cargoId +
                "\nCargo Name = " + cargoName +
                "\nCargo Type = " + cargoType +
                "\nCargo Weight = " + cargoWeight +
                "\nDestination = " + destination +
                "\nHazardous = " + hazardous +
                "\nStatus = " + cargoStatus +
                "\nCustomer = " +
                (customer != null ? customer.getUserName() : "N/A") +
                "\nContainer = " +
                (container != null ? container.getAssetName() : "Not Assigned") +
                "\nShipment = " +
                (shipment != null ? shipment.getShipmentId() : "Not Assigned") +
                '}';
    }
}
