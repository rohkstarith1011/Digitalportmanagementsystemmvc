package com.crimsonlogic.model.enums;

public enum ContainerSize {

    SMALL(5000),
    MEDIUM(20000),
    LARGE(45000);

    private final double maxCapacity;

    ContainerSize(double maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }
}