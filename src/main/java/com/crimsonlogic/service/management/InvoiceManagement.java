package com.crimsonlogic.service.management;

import java.time.LocalDateTime;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.InvoiceDAO;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.model.compositionclasses.administration.Invoice;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.NotificationType;
import com.crimsonlogic.model.enums.PaymentMethod;
import com.crimsonlogic.model.enums.PaymentStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.utility.IdGenerator;

public class InvoiceManagement {

    /*
     * =========================================================
     * AUTOMATIC INVOICE GENERATION
     * =========================================================
     */

    public void generateInvoice(
            Shipment shipment,
            SqlSession session
    ) throws OperationFailedException {

        try {

            /*
             * ============================
             * SHIPMENT VALIDATION
             * ============================
             */

            if (shipment == null) {

                throw new OperationFailedException(
                        "Shipment cannot be null."
                );

            }

            if (session == null) {

                throw new OperationFailedException(
                        "Database session cannot be null."
                );

            }

            /*
             * ============================
             * ARRIVAL VALIDATION
             * ============================
             */

            if (shipment.getShipmentStatus()
                    != ShipmentStatus.ARRIVED) {

                throw new OperationFailedException(
                        "Invoice can only be generated after Shipment arrival."
                );

            }

            /*
             * ============================
             * GET INVOICE DAO
             * ============================
             */

            InvoiceDAO invoiceDAO =
                    session.getMapper(
                            InvoiceDAO.class
                    );

            /*
             * ============================
             * PREVENT DUPLICATE INVOICE
             * ============================
             */

            Invoice existingInvoice =
                    invoiceDAO.getInvoiceByShipmentId(
                            shipment.getShipmentId()
                    );

            if (existingInvoice != null) {

                throw new OperationFailedException(
                        "Invoice has already been generated for this Shipment."
                );

            }

            /*
             * ============================
             * CHARGES
             * ============================
             *
             * Current project-level charges.
             */

            double cargoHandlingCharge =
                    500.0;

            double storageCharge =
                    300.0;

            /*
             * ============================
             * CREATE INVOICE
             * ============================
             */

            Invoice invoice =
                    new Invoice();

            invoice.setInvoiceId(
                    IdGenerator.generateInvoiceId()
            );

            invoice.setCargoHandlingCharge(
                    cargoHandlingCharge
            );

            invoice.setStorageCharge(
                    storageCharge
            );

            invoice.setPaymentStatus(
                    PaymentStatus.PENDING
            );

            /*
             * Payment method is selected
             * later by the customer.
             */

            invoice.setPaymentMethod(
                    null
            );

            /*
             * Invoice date/time is maintained
             * at application level.
             */

            invoice.setInvoiceDateTime(
                    LocalDateTime.now()
            );

            invoice.setShipment(
                    shipment
            );

            /*
             * totalAmount is calculated
             * by the Invoice POJO.
             */

            /*
             * ============================
             * INSERT INVOICE
             * ============================
             */

            int rows =
                    invoiceDAO.addInvoice(
                            invoice
                    );

            if (rows <= 0) {

                throw new OperationFailedException(
                        "Unable to Generate Invoice."
                );
            }

            /*
             * ============================
             * INVOICE NOTIFICATION
             * ============================
             */

            NotificationManagement notificationManagement =
                    new NotificationManagement();

            notificationManagement.createNotification(
                    shipment,
                    NotificationType.INVOICE,
                    "Your invoice has been generated. "
                            + "Payment of ₹"
                            + invoice.getTotalAmount()
                            + " is pending. Please complete the payment to collect your cargo.",
                    session
            );

            /*
             * DO NOT COMMIT HERE.
             *
             * ShipmentManagement owns the
             * transaction and will commit
             * everything together.
             */

            System.out.println(
                    "\n========== INVOICE GENERATED =========="
            );

            System.out.println(
                    "Invoice ID     : "
                            + invoice.getInvoiceId()
            );

            System.out.println(
                    "Shipment ID    : "
                            + shipment.getShipmentId()
            );

            System.out.println(
                    "Handling Charge: "
                            + invoice.getCargoHandlingCharge()
            );

            System.out.println(
                    "Storage Charge : "
                            + invoice.getStorageCharge()
            );

            System.out.println(
                    "Total Amount   : "
                            + invoice.getTotalAmount()
            );

            System.out.println(
                    "Payment Status : "
                            + invoice.getPaymentStatus()
            );

            System.out.println(
                    "Invoice Date   : "
                            + invoice.getInvoiceDateTime()
            );

        } catch (OperationFailedException exception) {

            throw exception;

        }

    }

    public void payInvoice(
            String invoiceId,
            PaymentMethod paymentMethod,
            SqlSession session
    ) throws OperationFailedException {

        try {

            /*
             * ============================
             * VALIDATION
             * ============================
             */

            if (invoiceId == null ||
                    invoiceId.trim().isEmpty()) {

                throw new OperationFailedException(
                        "Invoice ID cannot be empty."
                );

            }

            if (paymentMethod == null) {

                throw new OperationFailedException(
                        "Payment Method cannot be null."
                );

            }

            if (session == null) {

                throw new OperationFailedException(
                        "Database session cannot be null."
                );

            }

            invoiceId =
                    invoiceId
                            .trim()
                            .toUpperCase();

            /*
             * ============================
             * GET INVOICE DAO
             * ============================
             */

            InvoiceDAO invoiceDAO =
                    session.getMapper(
                            InvoiceDAO.class
                    );

            /*
             * ============================
             * FIND INVOICE
             * ============================
             */

            Invoice invoice =
                    invoiceDAO.getInvoiceById(
                            invoiceId
                    );

            if (invoice == null) {

                throw new OperationFailedException(
                        "Invoice not found."
                );

            }

            /*
             * ============================
             * PAYMENT STATUS VALIDATION
             * ============================
             */

            if (invoice.getPaymentStatus()
                    == PaymentStatus.PAID) {

                throw new OperationFailedException(
                        "Invoice has already been paid."
                );

            }

            if (invoice.getPaymentStatus()
                    != PaymentStatus.PENDING) {

                throw new OperationFailedException(
                        "Invoice is not available for payment."
                );

            }

            /*
             * ============================
             * SET PAYMENT DETAILS
             * ============================
             */

            invoice.setPaymentMethod(
                    paymentMethod
            );

            invoice.setPaymentStatus(
                    PaymentStatus.PAID
            );

            /*
             * ============================
             * UPDATE INVOICE
             * ============================
             */

            int rows =
                    invoiceDAO.updateInvoice(
                            invoice
                    );

            if (rows <= 0) {

                throw new OperationFailedException(
                        "Unable to process payment."
                );

            }
            
            NotificationManagement notificationManagement =
                    new NotificationManagement();

            notificationManagement.createNotification(
                    invoice.getShipment(),
                    NotificationType.PAYMENT,
                    "Payment successful. Your invoice "
                            + invoice.getInvoiceId()
                            + " has been paid. Your cargo is ready for collection.",
                    session
            );

            /*
             * ============================
             * PAYMENT SUCCESS
             * ============================
             */

            System.out.println(
                    "\n=========================================="
            );

            System.out.println(
                    "          PAYMENT SUCCESSFUL"
            );

            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "Invoice ID     : "
                            + invoice.getInvoiceId()
            );

            System.out.println(
                    "Amount Paid    : ₹"
                            + invoice.getTotalAmount()
            );

            System.out.println(
                    "Payment Method : "
                            + invoice.getPaymentMethod()
            );

            System.out.println(
                    "Payment Status : "
                            + invoice.getPaymentStatus()
            );

        } catch (OperationFailedException exception) {

            throw exception;

        }

    }
}