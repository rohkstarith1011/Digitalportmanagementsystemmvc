package com.crimsonlogic.model.enums;

public enum ContainerSize {

    SMALL(500),
    MEDIUM(1000),
    LARGE(2000);

    private final double maxCapacity;

    ContainerSize(double maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }
}