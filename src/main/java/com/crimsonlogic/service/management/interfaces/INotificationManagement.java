package com.crimsonlogic.service.management.interfaces;



import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.NotificationType;

/**
 * Defines notification-related operations used by the application.
 *
 * <p>This interface provides the contract for creating notifications,
 * viewing customer notifications, and updating notification read status.</p>
 */
public interface INotificationManagement {

    /**
     * Creates a system notification associated with a shipment.
     *
     * @param shipment shipment associated with the notification
     * @param notificationType type of notification being generated
     * @param message message content to be displayed to the customer
     * @param session active MyBatis database session
     */
    void createNotification(
            Shipment shipment,
            NotificationType notificationType,
            String message,
            SqlSession session
    );

    /**
     * Retrieves and displays notifications associated with a customer's
     * shipments.
     *
     * @param customerId identifier of the customer whose notifications
     *                   are being retrieved
     * @param session active MyBatis database session
     */
    void viewCustomerNotifications(
            String customerId,
            SqlSession session
    );

    /**
     * Marks a specific notification as read.
     *
     * @param notificationId identifier of the notification to be updated
     * @param session active MyBatis database session
     */
    void markNotificationAsRead(
            String notificationId,
            SqlSession session
    );
}
