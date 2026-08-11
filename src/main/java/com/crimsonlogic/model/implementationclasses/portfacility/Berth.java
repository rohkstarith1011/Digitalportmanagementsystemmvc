package com.crimsonlogic.model.implementationclasses.portfacility;

import com.crimsonlogic.model.abstractclasses.PortFacility;
import com.crimsonlogic.model.enums.BerthStatus;


public class Berth extends PortFacility {

    private BerthStatus berthStatus;
    private boolean occupied;



    public Berth(String facilityId, String facilityName, String facilityLocation, BerthStatus berthStatus, boolean occupied) {
        super(facilityId, facilityName, facilityLocation);
        this.berthStatus = berthStatus;
        this.occupied = occupied;
    }

    public Berth() {
    }


    public BerthStatus getBerthStatus() {
        return berthStatus;
    }

    public void setBerthStatus(BerthStatus berthStatus) {
        this.berthStatus = berthStatus;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    @Override
    public String toString() {
        return "Berth{" +
                super.toString() +
                "\nOccupied = " + occupied +
                "\nStatus = " + berthStatus +
                '}';
    }


}
