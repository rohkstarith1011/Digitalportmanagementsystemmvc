package com.crimsonlogic.utility;

public class IdGenerator {

    private IdGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    private static String generateId(String prefix) {
        int randomNumber = 1000 + (int) (Math.random() * 900);
        return prefix + randomNumber;
    }

    public static String generateAdminId() {
        return generateId("ADM");
    }

    public static String generateCustomerId() {
        return generateId("CUS");
    }

    public static String generatePortManagerId() {
        return generateId("PM");
    }

    public static String generateYardOperatorId() {
        return generateId("YO");
    }

    public static String generateCustomsOfficerId() {
        return generateId("CO");
    }

    public static String generateVesselId() {
        return generateId("VES");
    }

    public static String generateContainerId() {
        return generateId("CT");
    }

    public static String generateYardId() {
        return generateId("YRD");
    }	
    
    public static String generateCargoId() {
        return generateId("CAR");
    }

    public static String generateShipmentId() {
        return generateId("SHP");
    }

    public static String generateScheduleId() {
        return generateId("SCH");
    }

    public static String generateBerthId() {
        return generateId("BTH");
    }

    public static String generateInvoiceId() {
        return generateId("INV");
    }

    public static String generateNotificationId() {
        return generateId("NOT");
    }

    public static String generateClearanceId() {
        return generateId("CLR");
    }
}