package com.crimsonlogic.model.compositionclasses.administration;

import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.ClearanceStatus;
import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class CustomsClearance {
    private String clearanceId;
    private LocalDateTime inspectionDateTime;
    private LocalDateTime clearanceDateTime;
    private ClearanceStatus clearanceStatus;

    // HAS-A Relationships
// One CustomsClearance is handled by one CustomsOfficer.
// One CustomsClearance belongs to one Shipment.
    private CustomsOfficer customsOfficer;
    private Shipment shipment;

    public CustomsClearance(String clearanceId, LocalDateTime inspectionDateTime, LocalDateTime clearanceDateTime, ClearanceStatus clearanceStatus, CustomsOfficer customsOfficer, Shipment shipment) {
        this.clearanceId = clearanceId;
        this.inspectionDateTime = inspectionDateTime;
        this.clearanceDateTime = clearanceDateTime;
        this.clearanceStatus = clearanceStatus;
        this.customsOfficer = customsOfficer;
        this.shipment = shipment;
    }

    public CustomsClearance() {
    }


    public String getClearanceId() {
        return clearanceId;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public LocalDateTime getInspectionDateTime() {
        return inspectionDateTime;
    }

    public void setInspectionDateTime(LocalDateTime inspectionDateTime) {
        this.inspectionDateTime = inspectionDateTime;
    }

    public LocalDateTime getClearanceDateTime() {
        return clearanceDateTime;
    }

    public void setClearanceDateTime(LocalDateTime clearanceDateTime) {
        this.clearanceDateTime = clearanceDateTime;
    }

    public ClearanceStatus getClearanceStatus() {
        return clearanceStatus;
    }

    public void setClearanceStatus(ClearanceStatus clearanceStatus) {
        this.clearanceStatus = clearanceStatus;
    }

    public CustomsOfficer getCustomsOfficer() {
        return customsOfficer;
    }

    public void setCustomsOfficer(CustomsOfficer customsOfficer) {
        this.customsOfficer = customsOfficer;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
    @Override
    public String toString() {
        return "CustomsClearance{" +
                "\nClearance ID = " + clearanceId +
                "\nInspection Date & Time = " + inspectionDateTime +
                "\nClearance Date & Time = " + clearanceDateTime +
                "\nStatus = " + clearanceStatus +
                "\nCustoms Officer = " +
                (customsOfficer != null ? customsOfficer.getUserName() : "Not Assigned") +
                "\nShipment = " +
                (shipment != null ? shipment.getShipmentId() : "Not Assigned") +
                '}';
    }
}
