package com.crimsonlogic.model.implementationclasses.user;

import com.crimsonlogic.model.abstractclasses.User;
import com.crimsonlogic.model.enums.CustomsOfficerStatus;
import com.crimsonlogic.model.enums.InspectionZone;


public class CustomsOfficer extends User {
    private String licenseNumber;
    private InspectionZone inspectionZone;
    private CustomsOfficerStatus customsOfficerStatus;


    public CustomsOfficer() {
    }
    public CustomsOfficer(String userId,
                          String userName,
                          String userEmail,
                          String userPhNo,
                          String password,
                          String licenseNumber,
                          InspectionZone inspectionZone,
                          CustomsOfficerStatus customsOfficerStatus) {

        super(userId, userName, userEmail, userPhNo, password);

        this.licenseNumber = licenseNumber;
        this.inspectionZone = inspectionZone;
        this.customsOfficerStatus=customsOfficerStatus;
    }

    public InspectionZone getInspectionZone() {
        return inspectionZone;
    }

    public void setInspectionZone(InspectionZone inspectionZone) {
        this.inspectionZone = inspectionZone;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
    

    public CustomsOfficerStatus getCustomsOfficerStatus() {
		return customsOfficerStatus;
	}
	public void setCustomsOfficerStatus(CustomsOfficerStatus customsOfficerStatus) {
		this.customsOfficerStatus = customsOfficerStatus;
	}
	@Override
    public String toString() {
        return "CustomsOfficer{" +
                super.toString() +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", inspectionZone=" + inspectionZone +
                '}';
    }
}
