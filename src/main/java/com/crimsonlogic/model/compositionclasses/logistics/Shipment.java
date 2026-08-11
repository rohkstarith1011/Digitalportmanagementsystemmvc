package com.crimsonlogic.model.compositionclasses.logistics;

import com.crimsonlogic.model.compositionclasses.administration.CustomsClearance;
import com.crimsonlogic.model.compositionclasses.administration.Invoice;
import com.crimsonlogic.model.compositionclasses.administration.Notification;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.implementationclasses.user.Customer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Shipment {
    private String shipmentId;
    private LocalDateTime shipmentDate;
    private LocalDateTime expectedDeliveryDate;
    private ShipmentStatus shipmentStatus;

    // HAS-A Relationships
    private Customer customer;
    private Schedule schedule;
    private CustomsClearance customsClearance;
    private Invoice invoice;

    // One Shipment -> Many Cargo
    private List<Cargo> cargos;

    // One Shipment -> Many Notifications
    private List<Notification> notifications;

    public Shipment(String shipmentId,
                    LocalDateTime shipmentDate,
                    LocalDateTime expectedDeliveryDate,
                    ShipmentStatus shipmentStatus,
                    Customer customer,
                    Schedule schedule,
                    CustomsClearance customsClearance,
                    Invoice invoice) {

        this.shipmentId = shipmentId;
        this.shipmentDate = shipmentDate;
        this.expectedDeliveryDate = expectedDeliveryDate;
        this.shipmentStatus = shipmentStatus;
        this.customer = customer;
        this.schedule = schedule;
        this.customsClearance = customsClearance;
        this.invoice = invoice;

        this.cargos = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    public Shipment() {
        this.cargos = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public LocalDateTime getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(LocalDateTime shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public LocalDateTime getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public void setExpectedDeliveryDate(LocalDateTime expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public ShipmentStatus getShipmentStatus() {
        return shipmentStatus;
    }

    public void setShipmentStatus(ShipmentStatus shipmentStatus) {
        this.shipmentStatus = shipmentStatus;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public CustomsClearance getCustomsClearance() {
        return customsClearance;
    }

    public void setCustomsClearance(CustomsClearance customsClearance) {
        this.customsClearance = customsClearance;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public List<Cargo> getCargos() {
        return cargos;
    }

    public void setCargos(List<Cargo> cargos) {
        this.cargos = cargos;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }

    public void addCargo(Cargo cargo) {
        cargos.add(cargo);
    }

    public void removeCargo(Cargo cargo) {
        cargos.remove(cargo);
    }

    public void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public void removeNotification(Notification notification) {
        notifications.remove(notification);
    }
    public boolean hasInvoice() {
        return invoice != null;
    }

    public boolean hasCustomsClearance() {
        return customsClearance != null;
    }

    @Override
    public String toString() {
        return "Shipment{" +
                "\nShipment ID = " + shipmentId +
                "\nShipment Date = " + shipmentDate +
                "\nExpected Delivery = " + expectedDeliveryDate +
                "\nStatus = " + shipmentStatus +
                "\nCustomer = " + (customer != null ? customer.getUserName() : "N/A") +
                "\nSchedule = " + (schedule != null ? schedule.getScheduleId() : "Not Assigned") +
                "\nInvoice = " + (invoice != null ? invoice.getInvoiceId() : "Not Generated") +
                "\nCustoms Clearance = " +
                (customsClearance != null ? customsClearance.getClearanceStatus() : "Pending") +
                "\nCargo Count = " + (cargos != null ? cargos.size() : 0) +
                "\nNotification Count = " + (notifications != null ? notifications.size() : 0) +
                '}';
    }

}
