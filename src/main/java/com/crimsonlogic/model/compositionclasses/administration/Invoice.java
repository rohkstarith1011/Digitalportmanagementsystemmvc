package com.crimsonlogic.model.compositionclasses.administration;

import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.PaymentMethod;
import com.crimsonlogic.model.enums.PaymentStatus;

import java.time.LocalDateTime;


public class Invoice {
    private String invoiceId;
    private double cargoHandlingCharge;
    private double storageCharge;
    private double totalAmount;
    private PaymentStatus paymentStatus;
    private PaymentMethod paymentMethod;
    private LocalDateTime invoiceDateTime;

    // HAS-A Relationship:
    // One Invoice belongs to one Shipment.

    private Shipment shipment;

    public Invoice(String invoiceId,
                   double cargoHandlingCharge,
                   double storageCharge,
                   PaymentStatus paymentStatus,
                   LocalDateTime invoiceDateTime,
                   Shipment shipment) {

        this.invoiceId = invoiceId;
        this.cargoHandlingCharge = cargoHandlingCharge;
        this.storageCharge = storageCharge;
        this.paymentStatus = paymentStatus;
        this.invoiceDateTime = invoiceDateTime;
        this.shipment = shipment;

        calculateTotal();
    }

    public Invoice() {
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public double getCargoHandlingCharge() {
        return cargoHandlingCharge;
    }

    public void setCargoHandlingCharge(double cargoHandlingCharge) {
        this.cargoHandlingCharge = cargoHandlingCharge;
        calculateTotal();
    }

    public double getStorageCharge() {
        return storageCharge;
    }

    public void setStorageCharge(double storageCharge) {
        this.storageCharge = storageCharge;
        calculateTotal();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void calculateTotal() {
        this.totalAmount = cargoHandlingCharge + storageCharge;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getInvoiceDateTime() {
        return invoiceDateTime;
    }

    public void setInvoiceDateTime(LocalDateTime invoiceDateTime) {
        this.invoiceDateTime = invoiceDateTime;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "\nInvoice ID = " + invoiceId +
                "\nInvoice Date & Time = " + invoiceDateTime +
                "\nCargo Handling Charge = " + cargoHandlingCharge +
                "\nStorage Charge = " + storageCharge +
                "\nTotal Amount = " + totalAmount +
                "\nPayment Status = " + paymentStatus +
                "\nShipment = " +
                (shipment != null ? shipment.getShipmentId() : "Not Assigned") +
                '}';
    }


}
