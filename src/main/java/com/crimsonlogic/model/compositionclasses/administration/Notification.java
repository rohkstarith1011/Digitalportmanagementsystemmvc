package com.crimsonlogic.model.compositionclasses.administration;

import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.NotificationStatus;
import com.crimsonlogic.model.enums.NotificationType;


import java.time.LocalDateTime;


public class Notification {
    private String notificationId;
    private NotificationType notificationType;
    private NotificationStatus notificationStatus;
    private String message;
    private LocalDateTime notificationDateTime;
    // HAS-A Relationship:
// One Notification belongs to one Shipment.
    private Shipment shipment;


    public Notification(String notificationId,
                        NotificationType notificationType,
                        String message,
                        LocalDateTime notificationDateTime,
                        NotificationStatus notificationStatus,
                        Shipment shipment) {

        this.notificationId = notificationId;
        this.notificationType = notificationType;
        this.message = message;
        this.notificationDateTime = notificationDateTime;
        this.notificationStatus = notificationStatus;
        this.shipment = shipment;
    }

    public Notification() {
    }


    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(NotificationType notificationType) {
        this.notificationType = notificationType;
    }

    public NotificationStatus getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(NotificationStatus notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getNotificationDateTime() {
        return notificationDateTime;
    }

    public void setNotificationDateTime(LocalDateTime notificationDateTime) {
        this.notificationDateTime = notificationDateTime;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "\nNotification ID = " + notificationId +
                "\nType = " + notificationType +
                "\nMessage = " + message +
                "\nDate & Time = " + notificationDateTime +
                "\nStatus = " + notificationStatus +
                "\nShipment = " +
                (shipment != null ? shipment.getShipmentId() : "Not Assigned") +
                '}';
    }


}
