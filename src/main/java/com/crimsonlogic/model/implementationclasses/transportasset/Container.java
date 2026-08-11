package com.crimsonlogic.model.implementationclasses.transportasset;

import com.crimsonlogic.model.abstractclasses.TransportAsset;
import com.crimsonlogic.model.compositionclasses.logistics.Cargo;
import com.crimsonlogic.model.enums.ContainerSize;
import com.crimsonlogic.model.enums.ContainerStatus;
import com.crimsonlogic.model.enums.ContainerType;
import com.crimsonlogic.model.implementationclasses.portfacility.Yard;

import java.util.ArrayList;
import java.util.List;


public class Container extends TransportAsset {

    private ContainerType containerType;
    private ContainerSize containerSize;
    private double maxCapacity;
    private ContainerStatus containerStatus;
    private double currentCapacity;
    // HAS-A Relationship:
    // One Container carries multiple Cargo.
    private Vessel vessel;

    private Yard yard;

    // One Container carries multiple Cargo.
    private List<Cargo> cargos;

    public Container() {
        this.cargos=new ArrayList<>();
    }

    public Container(String assetId,
                     String assetName,
                     ContainerType containerType,
                     ContainerSize containerSize,
                     ContainerStatus containerStatus) {

        super(assetId, assetName);

        this.containerType = containerType;
        this.containerSize = containerSize;
        this.containerStatus = containerStatus;

        this.maxCapacity = containerSize.getMaxCapacity();

        this.cargos = new ArrayList<>();
    }

    public ContainerType getContainerType() {
        return containerType;
    }

    public void setContainerType(ContainerType containerType) {
        this.containerType = containerType;
    }

    public ContainerSize getContainerSize() {
        return containerSize;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }

    
    public double getCurrentCapacity() {
		return currentCapacity;
	}

	public void setCurrentCapacity(double currentCapacity) {
		this.currentCapacity = currentCapacity;
	}

	public void setMaxCapacity(double maxCapacity) {
		this.maxCapacity = maxCapacity;
	}

	public ContainerStatus getContainerStatus() {
        return containerStatus;
    }

    public void setContainerStatus(ContainerStatus containerStatus) {
        this.containerStatus = containerStatus;
    }

    public List<Cargo> getCargos() {
        return cargos;
    }

    public void setCargos(List<Cargo> cargos) {
        this.cargos = cargos;
    }

    public void setContainerSize(ContainerSize containerSize) {
        this.containerSize = containerSize;
        this.maxCapacity = containerSize.getMaxCapacity();
    }

    public void addCargo(Cargo cargo) {
        cargos.add(cargo);
    }

    public void removeCargo(Cargo cargo) {
        cargos.remove(cargo);
    }
    
    
    public Vessel getVessel() {
		return vessel;
	}

	public void setVessel(Vessel vessel) {
		this.vessel = vessel;
	}

	public Yard getYard() {
		return yard;
	}

	public void setYard(Yard yard) {
		this.yard = yard;
	}

	@Override
    public String toString() {
        return "Container{" +
                super.toString() +
                "\nType = " + containerType +
                "\nSize = " + containerSize +
                "\nMax Capacity = " + maxCapacity +
                "\nStatus = " + containerStatus +
                "\nCargo Count = " + (cargos != null ? cargos.size() : 0) +
                '}';
    }

    
}
