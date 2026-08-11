package com.crimsonlogic.model.implementationclasses.user;

import com.crimsonlogic.model.abstractclasses.User;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Customer extends User {

    private String gstNumber;
    private List<Shipment> shipments;
    private String companyName;

    public Customer() {
        this.shipments=new ArrayList<>();
    }

    public Customer(String userId, String userName, String userEmail, String userPhNo, String password, String gstNumber,  String companyName) {
        super(userId, userName, userEmail, userPhNo, password);
        this.gstNumber = gstNumber;
        this.companyName = companyName;
        this.shipments = new ArrayList<>();
    }


    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public List<Shipment> getShipments() {
        return shipments;
    }

    public void setShipments(List<Shipment> shipments) {
        this.shipments = shipments;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return "Customer{" +
                super.toString() +
                ", gstNumber='" + gstNumber + '\'' +
                ", companyName='" + companyName + '\'' +
                '}';
    }

    public void addShipment(Shipment shipment) {
        shipments.add(shipment);
    }

    public void removeShipment(Shipment shipment) {
        shipments.remove(shipment);
    }
}
