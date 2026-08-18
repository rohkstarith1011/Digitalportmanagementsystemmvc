package com.crimsonlogic.service.management.implementation;

	import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.session.SqlSession;

	import com.crimsonlogic.dao.NotificationDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.model.compositionclasses.administration.Notification;
	import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
	import com.crimsonlogic.model.enums.NotificationStatus;
	import com.crimsonlogic.model.enums.NotificationType;
import com.crimsonlogic.service.management.interfaces.INotificationManagement;
import com.crimsonlogic.utility.IdGenerator;

public class NotificationManagement implements INotificationManagement{
	

	    /*
	     * =========================================================
	     * CREATE SYSTEM NOTIFICATION
	     * =========================================================
	     */

	    public void createNotification(
	            Shipment shipment,
	            NotificationType notificationType,
	            String message,
	            SqlSession session
	    ) {

	        if (shipment == null) {

	            throw new IllegalArgumentException(
	                    "Shipment cannot be null."
	            );

	        }

	        if (notificationType == null) {

	            throw new IllegalArgumentException(
	                    "Notification Type cannot be null."
	            );

	        }

	        if (message == null ||
	                message.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                    "Notification message cannot be empty."
	            );

	        }

	        if (session == null) {

	            throw new IllegalArgumentException(
	                    "Database session cannot be null."
	            );

	        }

	        /*
	         * ============================
	         * GET DAO
	         * ============================
	         */

	        NotificationDAO notificationDAO =
	                session.getMapper(
	                        NotificationDAO.class
	                );

	        /*
	         * ============================
	         * CREATE NOTIFICATION
	         * ============================
	         */

	        Notification notification =
	                new Notification();

	        notification.setNotificationId(
	                IdGenerator.generateNotificationId()
	        );

	        notification.setNotificationType(
	                notificationType
	        );

	        notification.setNotificationStatus(
	                NotificationStatus.UNREAD
	        );

	        notification.setMessage(
	                message
	        );

	        notification.setNotificationDateTime(
	                LocalDateTime.now()
	        );

	        notification.setShipment(
	                shipment
	        );

	        /*
	         * ============================
	         * INSERT
	         * ============================
	         */

	        int rows =
	                notificationDAO.addNotification(
	                        notification
	                );

	        if (rows <= 0) {

	            throw new IllegalStateException(
	                    "Unable to create notification."
	            );

	        }

	        System.out.println(
	                "\nNotification Generated Successfully."
	        );

	        System.out.println(
	                "Notification ID : "
	                        + notification.getNotificationId()
	        );

	        System.out.println(
	                "Type            : "
	                        + notification.getNotificationType()
	        );

	        System.out.println(
	                "Message         : "
	                        + notification.getMessage()
	        );

	    }

	    public void viewCustomerNotifications(
	            String customerId,
	            SqlSession session
	    ) {

	        if (customerId == null ||
	                customerId.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                    "Customer ID cannot be empty."
	            );
	        }

	        if (session == null) {

	            throw new IllegalArgumentException(
	                    "Database session cannot be null."
	            );
	        }

	        customerId =
	                customerId
	                        .trim()
	                        .toUpperCase();

	        ShipmentDAO shipmentDAO =
	                session.getMapper(
	                        ShipmentDAO.class
	                );

	        NotificationDAO notificationDAO =
	                session.getMapper(
	                        NotificationDAO.class
	                );

	        List<Shipment> shipments =
	                shipmentDAO.getShipmentByCustomer(
	                        customerId
	                );

	        if (shipments == null ||
	                shipments.isEmpty()) {

	            System.out.println(
	                    "\nNo shipments found for this customer."
	            );

	            return;
	        }

	        boolean notificationFound = false;

	        System.out.println(
	                "\n========== MY NOTIFICATIONS ==========\n"
	        );

	        for (Shipment shipment : shipments) {

	            List<Notification> notifications =
	                    notificationDAO
	                            .getNotificationsByShipmentId(
	                                    shipment.getShipmentId()
	                            );

	            if (notifications == null ||
	                    notifications.isEmpty()) {

	                continue;
	            }

	            for (Notification notification :
	                    notifications) {

	                notificationFound = true;

	                /*
	                 * =========================================
	                 * DISPLAY NOTIFICATION
	                 * =========================================
	                 */

	                System.out.println(
	                        "\n----------------------------------------"
	                );

	                System.out.println(
	                        "Notification ID : "
	                                + notification.getNotificationId()
	                );

	                System.out.println(
	                        "Shipment ID     : "
	                                + shipment.getShipmentId()
	                );

	                System.out.println(
	                        "Type            : "
	                                + notification.getNotificationType()
	                );

	                /*
	                 * DO NOT DISPLAY READ / UNREAD
	                 */

	                System.out.println(
	                        "Message         : "
	                                + notification.getMessage()
	                );

	                System.out.println(
	                        "Date            : "
	                                + notification
	                                        .getNotificationDateTime()
	                );

	                System.out.println(
	                        "----------------------------------------"
	                );

	                /*
	                 * =========================================
	                 * MARK AS READ
	                 * =========================================
	                 */

	                if (notification.getNotificationStatus()
	                        == NotificationStatus.UNREAD) {

	                    notification.setNotificationStatus(
	                            NotificationStatus.READ
	                    );

	                    int rows =
	                            notificationDAO.updateNotification(
	                                    notification
	                            );

	                    if (rows <= 0) {

	                        session.rollback();

	                        throw new IllegalStateException(
	                                "Unable to mark Notification "
	                                + notification.getNotificationId()
	                                + " as READ."
	                        );
	                    }
	                }
	            }
	        }

	        if (!notificationFound) {

	            System.out.println(
	                    "\nNo notifications available."
	            );

	            return;
	        }

	        /*
	         * =========================================
	         * COMMIT READ STATUS
	         * =========================================
	         */

	        session.commit();

	        System.out.println(
	                "\nAll notifications have been marked as READ."
	        );
	    }
	    public void markNotificationAsRead(
	            String notificationId,
	            SqlSession session
	    ) {

	        if (notificationId == null ||
	                notificationId.trim().isEmpty()) {

	            throw new IllegalArgumentException(
	                    "Notification ID cannot be empty."
	            );
	        }

	        if (session == null) {

	            throw new IllegalArgumentException(
	                    "Database session cannot be null."
	            );
	        }

	        notificationId =
	                notificationId
	                        .trim()
	                        .toUpperCase();

	        NotificationDAO notificationDAO =
	                session.getMapper(
	                        NotificationDAO.class
	                );

	        Notification notification =
	                notificationDAO.getNotificationById(
	                        notificationId
	                );

	        if (notification == null) {

	            throw new IllegalArgumentException(
	                    "Notification not found."
	            );
	        }

	        if (notification.getNotificationStatus()
	                == NotificationStatus.READ) {

	            System.out.println(
	                    "\nNotification is already marked as READ."
	            );

	            return;
	        }

	        notification.setNotificationStatus(
	                NotificationStatus.READ
	        );

	        int rows =
	                notificationDAO.updateNotification(
	                        notification
	                );

	        if (rows <= 0) {

	            throw new IllegalStateException(
	                    "Unable to mark notification as READ."
	            );
	        }

	        session.commit();

	        System.out.println(
	                "\nNotification marked as READ successfully."
	        );
	    }
}

