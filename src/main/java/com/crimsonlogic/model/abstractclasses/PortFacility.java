package com.crimsonlogic.model.abstractclasses;

import java.util.Objects;

public abstract class PortFacility {
    private String facilityId;
    private String facilityName;
    private String facilityLocation;

    public PortFacility() {
    }

    public PortFacility(String facilityId,
                        String facilityName,
                        String facilityLocation) {

        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.facilityLocation = facilityLocation;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(String facilityId) {
        this.facilityId = facilityId;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getFacilityLocation() {
        return facilityLocation;
    }

    public void setFacilityLocation(String facilityLocation) {
        this.facilityLocation = facilityLocation;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PortFacility that = (PortFacility) o;
        return Objects.equals(facilityId, that.facilityId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(facilityId);
    }

    @Override
    public String toString() {
        return "\n" +
                "Id = " + facilityId +
                "\nName = " + facilityName +
                "\nLocation = " + facilityLocation;
    }
}
