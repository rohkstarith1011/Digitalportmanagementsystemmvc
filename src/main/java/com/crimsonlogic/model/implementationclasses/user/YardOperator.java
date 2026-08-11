package com.crimsonlogic.model.implementationclasses.user;

import com.crimsonlogic.model.abstractclasses.User;
import com.crimsonlogic.model.enums.EquipmentType;
import com.crimsonlogic.model.enums.YardOperatorStatus;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;


public class YardOperator extends User {
    private EquipmentType equipmentType;
    // HAS-A Relationship: One YardOperator is assigned to one Yard
    private Yard assignedYard;
    private YardOperatorStatus yardOperatorStatus;
    public YardOperator() {
    }

    public YardOperator(String userId,
                        String userName,
                        String userEmail,
                        String userPhNo,
                        String password,
                        EquipmentType equipmentType,
                        Yard assignedYard,
                        YardOperatorStatus yardOperatorStatus) {

        super(userId, userName, userEmail, userPhNo, password);

        this.equipmentType = equipmentType;
        this.assignedYard = assignedYard;
        this.yardOperatorStatus=yardOperatorStatus;
    }

    public Yard getAssignedYard() {
        return assignedYard;
    }

    public void setAssignedYard(Yard assignedYard) {
        this.assignedYard = assignedYard;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }
    
    public YardOperatorStatus getYardOperatorStatus() {
		return yardOperatorStatus;
	}

	public void setYardOperatorStatus(YardOperatorStatus yardOperatorStatus) {
		this.yardOperatorStatus = yardOperatorStatus;
	}

	@Override
    public String toString() {
        return "YardOperator{" +
                super.toString() +
                ", equipmentType= " + equipmentType + '\'' +
                ", assignedYard= " +
                (assignedYard != null ? assignedYard.getFacilityName() : "Not Assigned") +
                '}';
    }

}
