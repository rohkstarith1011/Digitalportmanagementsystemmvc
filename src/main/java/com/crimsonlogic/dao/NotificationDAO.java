package com.crimsonlogic.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.compositionclasses.administration.Notification;

public interface NotificationDAO {

    int addNotification(
            Notification notification
    );

    int updateNotification(
            Notification notification
    );

    Notification getNotificationById(
            String notificationId
    );

    List<Notification> getNotificationsByShipmentId(
            String shipmentId
    );

    List<Notification> getAllNotifications();

}