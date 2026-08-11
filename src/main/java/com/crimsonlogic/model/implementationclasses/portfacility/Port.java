package com.crimsonlogic.model.implementationclasses.portfacility;

import com.crimsonlogic.model.abstractclasses.PortFacility;
import com.crimsonlogic.model.enums.PortStatus;

import java.util.Objects;

public class Port extends PortFacility {
    private String portCountry;
    private String portCity;
    private PortStatus portStatus;

    //Port HAS-A YARD , Port HAS-A Berth

    public Port() {
    }

    public Port(String facilityId, String facilityName, String facilityLocation, String portCountry, String portCity, PortStatus portStatus) {
        super(facilityId, facilityName, facilityLocation);
        this.portCountry = portCountry;
        this.portCity = portCity;
        this.portStatus = portStatus;
    }


    public String getPortCountry() {
        return portCountry;
    }

    public void setPortCountry(String portCountry) {
        this.portCountry = portCountry;
    }

    public String getPortCity() {
        return portCity;
    }

    public void setPortCity(String portCity) {
        this.portCity = portCity;
    }

    public PortStatus getPortStatus() {
        return portStatus;
    }

    public void setPortStatus(PortStatus portStatus) {
        this.portStatus = portStatus;
    }
    @Override
    public String toString() {
        return "Port{" +
                super.toString() +
                "\nCountry = " + portCountry +
                "\nCity = " + portCity +
                "\nStatus = " + portStatus +
                '}';
    }


}
