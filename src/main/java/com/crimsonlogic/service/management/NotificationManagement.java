package com.crimsonlogic.service.management;

	import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.session.SqlSession;

	import com.crimsonlogic.dao.NotificationDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.model.compositionclasses.administration.Notification;
	import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
	import com.crimsonlogic.model.enums.NotificationStatus;
	import com.crimsonlogic.model.enums.NotificationType;
	import com.crimsonlogic.utility.IdGenerator;

public class NotificationManagement  {
	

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
	                "\n========== MY NOTIFICATIONS =========="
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

	                System.out.println(
	                        "Status          : "
	                                + notification.getNotificationStatus()
	                );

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
	            }
	        }

	        if (!notificationFound) {

	            System.out.println(
	                    "\nNo notifications available."
	            );
	        }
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

//    ValidationClass regex = new ValidationClass();
//
//    private static ArrayList<Notification>
//            notificationList =
//            new ArrayList<>();
//
//    Scanner scanner =
//            new Scanner(System.in);
//
//
//    @Override
//    public void updateStatus() {
//
//        System.out.print(
//                "Enter Notification Id : "
//        );
//
//        try {
//
//            String notificationId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateNotificationId(
//                    notificationId
//            )) {
//
//                throw new InvalidDataException(
//                        "Invalid Notification Id. Format : NOT001"
//                );
//            }
//
//            Notification notification =
//                    notificationList.stream()
//                            .filter(
//                                    currentNotification ->
//                                            currentNotification
//                                                    .getNotificationId()
//                                                    .equalsIgnoreCase(
//                                                            notificationId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(notification == null) {
//
//                System.out.println(
//                        "Notification Not Found"
//                );
//
//                return;
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter New Status :PENDING\n" +
//                            "SENT\n" +
//                            "READ "
//            );
//
//            String status =
//                    scanner.nextLine().toUpperCase();
//
//            notification.setNotificationStatus(
//                    status
//            );
//
//            System.out.println(
//                    "Notification Status Updated Successfully"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void createNotification() {
//
//        try {
//
//            System.out.print(
//                    "Enter Notification Id : "
//            );
//
//            String notificationId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateNotificationId(
//                    notificationId
//            )) {
//
//                throw new InvalidDataException(
//                        "Invalid Notification Id. Format : NOT001"
//                );
//            }
//
//            scanner.nextLine();
//
//            System.out.print(
//                    "Enter Notification Type : SHIPMENT UPDATE\n" +
//                            "CUSTOMS ALERT\n" +
//                            "INVOICE GENERATED\n" +
//                            "CARGO STATUS UPDATE"
//            );
//
//            String notificationType =
//                    scanner.nextLine().toUpperCase();
//
//            System.out.print(
//                    "Enter Notification Message : "
//            );
//
//            String message =
//                    scanner.nextLine().toUpperCase();
//
//            Notification notification =
//                    new Notification();
//
//            notification.setNotificationId(
//                    notificationId
//            );
//
//            notification.setNotificationType(
//                    notificationType
//            );
//
//            notification.setMessage(
//                    message
//            );
//
//            notification.setNotificationDate(
//                    LocalDate.now()
//            );
//
//            notification.setNotificationStatus(
//                    "PENDING"
//            );
//
//            notificationList.add(
//                    notification
//            );
//
//            System.out.println(
//                    "Notification Created Successfully"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void sendNotification() {
//
//        System.out.print(
//                "Enter Notification Id : "
//        );
//
//        try {
//
//            String notificationId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateNotificationId(
//                    notificationId
//            )) {
//
//                throw new InvalidDataException(
//                        "Invalid Notification Id. Format : NOT001"
//                );
//            }
//
//            Notification notification =
//                    notificationList.stream()
//                            .filter(
//                                    currentNotification ->
//                                            currentNotification
//                                                    .getNotificationId()
//                                                    .equalsIgnoreCase(
//                                                            notificationId
//                                                    )
//                            )
//                            .findFirst()
//                            .orElse(null);
//
//            if(notification == null) {
//
//                System.out.println(
//                        "Notification Not Found"
//                );
//
//                return;
//            }
//
//            notification.setNotificationStatus(
//                    "SENT"
//            );
//
//            System.out.println(
//                    "\n===== NOTIFICATION ====="
//            );
//
//            System.out.println(
//                    notification
//            );
//
//            System.out.println(
//                    "\nNotification Sent Successfully"
//            );
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//
//    public void findNotificationById() {
//
//        System.out.print(
//                "Enter Notification Id : "
//        );
//
//        try {
//
//            String notificationId =
//                    scanner.next().toUpperCase();
//
//            if(!regex.validateNotificationId(
//                    notificationId
//            )) {
//
//                throw new InvalidDataException(
//                        "Invalid Notification Id. Format : NOT001"
//                );
//            }
//
//            Optional<Notification> notification =
//                    notificationList.stream()
//                            .filter(
//                                    currentNotification ->
//                                            currentNotification
//                                                    .getNotificationId()
//                                                    .equalsIgnoreCase(
//                                                            notificationId
//                                                    )
//                            )
//                            .findFirst();
//
//            if(notification.isPresent()) {
//
//                System.out.println(
//                        notification.get()
//                );
//            }
//            else {
//
//                System.out.println(
//                        "Notification Not Found"
//                );
//            }
//
//        }
//        catch(InvalidDataException msg) {
//
//            System.out.println(
//                    msg.getMessage()
//            );
//        }
//    }
//    public void viewAllNotifications() {
//
//        notificationList.forEach(
//                System.out::println
//        );
//    }
//    public void viewUnreadNotifications() {
//
//        notificationList.stream()
//                .filter(
//                        notification ->
//                                notification
//                                        .getNotificationStatus()
//                                        .equalsIgnoreCase(
//                                                "PENDING"
//                                        )
//                )
//                .forEach(
//                        System.out::println
//                );
//    }
//    public void notificationAnalytics() {
//
//        int choice;
//
//        while(true){
//
//            System.out.println(
//                    "\n===== NOTIFICATION ANALYTICS ====="
//            );
//
//            System.out.println(
//                    "1. Total Notifications"
//            );
//
//            System.out.println(
//                    "2. Notification Status Count"
//            );
//
//            System.out.println(
//                    "3. Notification Type Count"
//            );
//
//            System.out.println(
//                    "0. Back"
//            );
//
//            System.out.print(
//                    "Enter Choice : "
//            );
//
//            choice = scanner.nextInt();
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.println(
//                            "\nTotal Notifications : "
//                                    + notificationList.size()
//                    );
//
//                    break;
//
//                case 2:
//
//                    System.out.println(
//                            "\nNotification Status Count"
//                    );
//
//                    notificationList.stream()
//                            .collect(
//                                    Collectors.groupingBy(
//                                            Notification::getNotificationStatus,
//                                            Collectors.counting()
//                                    )
//                            )
//                            .forEach(
//                                    (status, count) ->
//                                            System.out.println(
//                                                    status
//                                                            + " : "
//                                                            + count
//                                            )
//                            );
//
//                    break;
//
//                case 3:
//
//                    System.out.println(
//                            "\nNotification Type Count"
//                    );
//
//                    notificationList.stream()
//                            .collect(
//                                    Collectors.groupingBy(
//                                            Notification::getNotificationType,
//                                            Collectors.counting()
//                                    )
//                            )
//                            .forEach(
//                                    (type, count) ->
//                                            System.out.println(
//                                                    type
//                                                            + " : "
//                                                            + count
//                                            )
//                            );
//
//                    break;
//
//                case 0:
//
//                    return;
//
//                default:
//
//                    System.out.println(
//                            "Invalid Choice"
//                    );
//            }
//
//        }
//    }
//
//
//}
