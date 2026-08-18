package com.crimsonlogic.utility;

import java.time.LocalDateTime;

public class ValidationClass {

    private ValidationClass() {
        throw new UnsupportedOperationException("Utility Class");
    }

    // ===================== ADMIN =====================

    public static boolean validateAdminId(String adminId) {
        return adminId.matches("^ADM\\d{3}$");
    }

    public static boolean validateAdminName(String adminName) {
        return adminName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    // ===================== PORT MANAGER =====================

    public static boolean validatePortManagerId(String portManagerId) {
        return portManagerId.matches("^PM\\d{4}$");
    }

    public static boolean validatePortManagerName(String portManagerName) {
        return portManagerName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    // ===================== YARD OPERATOR =====================

    public static boolean validateYardOperatorId(String yardOperatorId) {
        return yardOperatorId.matches("^YO\\d{4}$");
    }

    public static boolean validateYardOperatorName(String yardOperatorName) {
        return yardOperatorName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    // ===================== CUSTOMER =====================

    public static boolean validateCustomerId(String customerId) {
        return customerId.matches("^CUS\\d{4}$");
    }
    public static boolean validateCustomerName(String customerName) {
        return customerName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    public static boolean validateCompanyName(String companyName) {
        return companyName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }
 // ===================== CARGO =====================

    public static boolean validateCargoId(String cargoId) {
        return cargoId.matches("^CAR\\d{4}$");
    }

    public static boolean validateCargoName(String cargoName) {
        return cargoName.matches("^[A-Za-z0-9 ]{3,100}$");
    }

    public static boolean validateCargoWeight(double cargoWeight) {
        return cargoWeight > 0 && cargoWeight <= 2500;
    }

    public static boolean validateDestination(String destination) {
        return destination.matches("^[A-Za-z ]{3,100}$");
    }

    // ===================== VESSEL =====================

    public static boolean validateVesselId(String vesselId) {
        return vesselId.matches("^VES\\d{3}$");
    }

    public static boolean validateVesselName(String vesselName) {
        return vesselName.matches("^[A-Za-z ]+$");
    }
    public static boolean validateVesselFlag(String vesselFlag) {

        return vesselFlag != null
                && vesselFlag.matches("^[A-Za-z ]{3,30}$");

    }

    // ===================== CONTAINER =====================

    public static boolean validateContainerName(String containerName) {
        return containerName != null &&
               containerName.matches("^[A-Z0-9 ]{3,100}$");
    }

    public static boolean validateContainerId(String containerId) {
        return containerId != null &&
               containerId.matches("^CT\\d{4}$");
    }

    // ===================== SHIPMENT =====================

    public static boolean validateShipmentId(String shipmentId) {
        return shipmentId.matches("^SHP\\d{4}$");
    }

   
 // ===================== SCHEDULE =====================

    public static boolean validateScheduleId(String scheduleId) {
        return scheduleId.matches("^SCH\\d{4}$");
    }

    public static boolean validateDepartureDateTime(LocalDateTime departureDateTime) {

        return departureDateTime != null &&
               !departureDateTime.isBefore(LocalDateTime.now());

    }

    public static boolean validateArrivalDateTime(
            LocalDateTime departureDateTime,
            LocalDateTime arrivalDateTime) {

        return arrivalDateTime != null &&
               arrivalDateTime.isAfter(departureDateTime);

    }

    // ===================== INVOICE =====================

    public static boolean validateInvoiceId(String invoiceId) {
        return invoiceId.matches("^INV\\d{4}$");
    }

 // ================= CUSTOMS CLEARANCE =================

    public static boolean validateClearanceId(String clearanceId) {

        return clearanceId != null &&
                clearanceId.matches("^CLR\\d{4}$");

    }

    public static boolean validateInspectionDateTime(
            LocalDateTime inspectionDateTime) {

        return inspectionDateTime != null;

    }

    public static boolean validateClearanceDateTime(
            LocalDateTime inspectionDateTime,
            LocalDateTime clearanceDateTime) {

        return clearanceDateTime != null &&
                !clearanceDateTime.isBefore(inspectionDateTime);

    }

    // ===================== NOTIFICATION =====================

    public static boolean validateNotificationId(String notificationId) {
        return notificationId.matches("^NOT\\d{4}$");
    }

    // ===================== PORT =====================

    public static boolean validatePortId(String portId) {
        return portId.matches("^PRT\\d{3}$");
    }

    // ===================== BERTH =====================

    public static boolean validateBerthId(String berthId) {
        return berthId.matches("^BTH\\d{3}$");
    }
    public static boolean validateBerthName(String berthName) {
        return berthName.matches("^[A-Za-z ]{3,50}$");
    }

    // ===================== YARD =====================

    public static boolean validateYardId(String yardId) {
        return yardId.matches("^YAR\\d{3}$");
    }
    
    public static boolean validateYardName(String yardName) {
        return yardName.matches("^[A-Za-z ]{3,50}$");
    }

    // ===================== COMMON =====================

    public static boolean validateEmail(String email) {
        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean validatePhoneNumber(String phoneNumber) {
        return phoneNumber.matches("^[6-9]\\d{9}$");
    }

    public static boolean validatePassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$");    }

    public static boolean validateGSTNumber(String gstNumber) {
        return gstNumber.matches("^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[A-Z0-9]{3}$");
    }
    
    public static boolean validateCustomsOfficerName(String customsOfficerName) {
        return customsOfficerName.matches("^(?=.{3,50}$)[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    public static boolean validateLicenseNumber(String licenseNumber) {
        return licenseNumber.matches("^[A-Z]{3}\\d{5}$");
    }
    
    public static boolean validateCustomsOfficerId(
            String customsOfficerId) {

        return customsOfficerId != null
                && customsOfficerId.matches("^CO\\d{4}$");

    }
    
}