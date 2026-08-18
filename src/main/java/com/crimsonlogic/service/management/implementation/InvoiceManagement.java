package com.crimsonlogic.service.management.implementation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.dao.InvoiceDAO;
import com.crimsonlogic.dao.ShipmentDAO;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.model.compositionclasses.administration.Invoice;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.enums.NotificationType;
import com.crimsonlogic.model.enums.PaymentMethod;
import com.crimsonlogic.model.enums.PaymentStatus;
import com.crimsonlogic.model.enums.ScheduleStatus;
import com.crimsonlogic.model.enums.ShipmentStatus;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.management.interfaces.IInvoiceManagement;
import com.crimsonlogic.utility.IdGenerator;
import com.crimsonlogic.utility.MyBatisUtil;

public class InvoiceManagement implements IInvoiceManagement {

	private Scanner scanner = new Scanner(System.in);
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
             * =========================================
             * INVOICE ELIGIBILITY VALIDATION
             * =========================================
             */

            if (shipment.getShipmentStatus()
                    != ShipmentStatus.ARRIVED) {

                throw new OperationFailedException(
                        "Invoice can only be generated after Shipment arrival."
                );
            }

            if (shipment.getSchedule() == null) {

                throw new OperationFailedException(
                        "Invoice cannot be generated because Shipment "
                        + shipment.getShipmentId()
                        + " is not assigned to a Schedule."
                );
            }

            if (shipment.getSchedule().getScheduleStatus()
                    != ScheduleStatus.COMPLETED) {

                throw new OperationFailedException(
                        "Invoice can only be generated after Schedule "
                        + shipment.getSchedule().getScheduleId()
                        + " is completed."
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
    public void viewCustomerInvoices(Customer customer) {

        SqlSession session = null;

        try {

            session =
                    MyBatisUtil
                            .getSqlSessionFactory()
                            .openSession();

            ShipmentDAO shipmentDAO =
                    session.getMapper(
                            ShipmentDAO.class
                    );

            InvoiceDAO invoiceDAO =
                    session.getMapper(
                            InvoiceDAO.class
                    );

            System.out.println(
                    "\n========== MY INVOICES ==========\n"
            );

            /*
             * =========================================
             * GET CUSTOMER SHIPMENTS
             * =========================================
             */

            List<Shipment> shipments =
                    shipmentDAO.getShipmentByCustomer(
                            customer.getUserId()
                    );

            if (shipments == null ||
                    shipments.isEmpty()) {

                System.out.println(
                        "No Shipments Found."
                );

                return;
            }

            /*
             * =========================================
             * COLLECT CUSTOMER INVOICES
             * =========================================
             */

            List<Invoice> invoices =
                    new ArrayList<>();

            for (Shipment shipment : shipments) {

                Invoice invoice =
                        invoiceDAO.getInvoiceByShipmentId(
                                shipment.getShipmentId()
                        );

                if (invoice != null) {

                    invoices.add(invoice);

                }
            }

            if (invoices.isEmpty()) {

                System.out.println(
                        "No Invoices have been generated for your Shipments."
                );

                return;
            }

            /*
             * =========================================
             * DISPLAY INVOICES
             * =========================================
             */

            System.out.printf(
                    "%-12s %-12s %-15s %-15s%n",
                    "INVOICE ID",
                    "SHIPMENT ID",
                    "TOTAL",
                    "PAYMENT STATUS"
            );

            System.out.println(
                    "------------------------------------------------------------"
            );

            for (Invoice invoice : invoices) {

                System.out.printf(
                        "%-12s %-12s ₹%-14.2f %-15s%n",
                        invoice.getInvoiceId(),
                        invoice.getShipment().getShipmentId(),
                        invoice.getTotalAmount(),
                        invoice.getPaymentStatus()
                );
            }

            /*
             * =========================================
             * SELECT INVOICE
             * =========================================
             */

            System.out.print(
                    "\nEnter Invoice ID to View : "
            );

            String invoiceId =
                    scanner.nextLine()
                            .trim()
                            .toUpperCase();

            Invoice selectedInvoice = null;

            for (Invoice invoice : invoices) {

                if (invoice.getInvoiceId()
                        .equals(invoiceId)) {

                    selectedInvoice = invoice;

                    break;
                }
            }

            if (selectedInvoice == null) {

                System.out.println(
                        "Invalid Invoice ID or Invoice does not belong to you."
                );

                return;
            }

            /*
             * =========================================
             * DISPLAY FULL INVOICE
             * =========================================
             */

            System.out.println(
                    "\n========== INVOICE DETAILS ==========\n"
            );

            System.out.println(
                    "Invoice ID          : "
                            + selectedInvoice.getInvoiceId()
            );

            System.out.println(
                    "Shipment ID         : "
                            + selectedInvoice
                                    .getShipment()
                                    .getShipmentId()
            );

            System.out.printf(
                    "Cargo Handling     : ₹%.2f%n",
                    selectedInvoice
                            .getCargoHandlingCharge()
            );

            System.out.printf(
                    "Storage Charge     : ₹%.2f%n",
                    selectedInvoice
                            .getStorageCharge()
            );

            System.out.printf(
                    "Total Amount       : ₹%.2f%n",
                    selectedInvoice
                            .getTotalAmount()
            );

            System.out.println(
                    "Payment Status      : "
                            + selectedInvoice
                                    .getPaymentStatus()
            );

            System.out.println(
                    "Payment Method      : "
                            + selectedInvoice
                                    .getPaymentMethod()
            );

            System.out.println(
                    "Invoice Date        : "
                            + selectedInvoice
                                    .getInvoiceDateTime()
            );

            /*
             * =========================================
             * PAYMENT PROMPT
             * =========================================
             */

            if (selectedInvoice.getPaymentStatus()
                    == PaymentStatus.PAID) {

                System.out.println(
                        "\nInvoice has already been PAID."
                );

                return;
            }

            System.out.println(
                    "\nDo you want to pay this invoice now?"
            );

            System.out.println(
                    "1. Pay Now"
            );

            System.out.println(
                    "2. Later"
            );

            System.out.print(
                    "\nEnter Choice : "
            );

            String paymentChoice =
                    scanner.nextLine()
                            .trim();

            if (!paymentChoice.equals("1")) {

                System.out.println(
                        "\nPayment postponed. "
                        + "Invoice remains PENDING."
                );

                return;
            }

            /*
             * =========================================
             * PAYMENT METHOD
             * =========================================
             */

            System.out.println(
                    "\n========== PAYMENT METHOD ==========\n"
            );

            System.out.println(
                    "1. UPI"
            );

            System.out.println(
                    "2. CREDIT CARD"
            );

            System.out.println(
                    "3. DEBIT CARD"
            );

            System.out.print(
                    "\nEnter Choice : "
            );

            String methodChoice =
                    scanner.nextLine()
                            .trim();

            PaymentMethod paymentMethod;


            /*
             * =========================================
             * UPI
             * =========================================
             */

            if (methodChoice.equals("1")) {

                paymentMethod =
                        PaymentMethod.UPI;

                System.out.println(
                        "\n========== UPI PAYMENT ==========\n"
                );

                System.out.print(
                        "Enter UPI ID : "
                );

                String upiId =
                        scanner.nextLine()
                                .trim();

                if (upiId.isEmpty()) {

                    System.out.println(
                            "UPI ID cannot be empty."
                    );

                    return;
                }

                System.out.println(
                        "\n----------------------------------------"
                );

                System.out.println(
                        "UPI ID       : " + upiId
                );

                System.out.printf(
                        "Amount       : ₹%.2f%n",
                        selectedInvoice.getTotalAmount()
                );

                System.out.println(
                        "----------------------------------------"
                );

                System.out.println(
                        "\n1. PAY"
                );

                System.out.println(
                        "2. CANCEL"
                );

                System.out.print(
                        "\nEnter Choice : "
                );

                String payChoice =
                        scanner.nextLine()
                                .trim();

                if (!payChoice.equals("1")) {

                    System.out.println(
                            "\nPayment Cancelled."
                    );

                    return;
                }

                /*
                 * =========================================
                 * UPI PIN
                 * =========================================
                 */

                System.out.print(
                        "\nEnter 4-Digit UPI PIN : "
                );

                String upiPin =
                        scanner.nextLine()
                                .trim();

                if (!upiPin.matches("\\d{4}")) {

                    System.out.println(
                            "Invalid UPI PIN. "
                                    + "PIN must contain exactly 4 digits."
                    );

                    return;
                }

                System.out.println(
                        "\nProcessing UPI Payment..."
                );
            }


            /*
             * =========================================
             * CREDIT CARD
             * =========================================
             */

            else if (methodChoice.equals("2")) {

                paymentMethod =
                        PaymentMethod.CREDIT_CARD;

                System.out.println(
                        "\n========== CREDIT CARD PAYMENT ==========\n"
                );

                System.out.print(
                        "Enter Card Number : "
                );

                String cardNumber =
                        scanner.nextLine()
                                .trim();

                if (!cardNumber.matches("\\d{16}")) {

                    System.out.println(
                            "Invalid Card Number. "
                                    + "Card number must contain 16 digits."
                    );

                    return;
                }

                System.out.print(
                        "Enter Expiry (MM/YY) : "
                );

                String expiry =
                        scanner.nextLine()
                                .trim();

                System.out.print(
                        "Enter CVV : "
                );

                String cvv =
                        scanner.nextLine()
                                .trim();

                if (!cvv.matches("\\d{3}")) {

                    System.out.println(
                            "Invalid CVV. CVV must contain 3 digits."
                    );

                    return;
                }

                System.out.println(
                        "\n----------------------------------------"
                );

                System.out.printf(
                        "Amount       : ₹%.2f%n",
                        selectedInvoice.getTotalAmount()
                );

                System.out.println(
                        "----------------------------------------"
                );

                System.out.println(
                        "\n1. PAY"
                );

                System.out.println(
                        "2. CANCEL"
                );

                System.out.print(
                        "\nEnter Choice : "
                );

                String payChoice =
                        scanner.nextLine()
                                .trim();

                if (!payChoice.equals("1")) {

                    System.out.println(
                            "\nPayment Cancelled."
                    );

                    return;
                }

                /*
                 * =========================================
                 * CARD PIN
                 * =========================================
                 */

                System.out.print(
                        "\nEnter 4-Digit Card PIN : "
                );

                String cardPin =
                        scanner.nextLine()
                                .trim();

                if (!cardPin.matches("\\d{4}")) {

                    System.out.println(
                            "Invalid PIN. "
                                    + "PIN must contain exactly 4 digits."
                    );

                    return;
                }

                System.out.println(
                        "\nProcessing Credit Card Payment..."
                );
            }


            /*
             * =========================================
             * DEBIT CARD
             * =========================================
             */

            else if (methodChoice.equals("3")) {

                paymentMethod =
                        PaymentMethod.DEBIT_CARD;

                System.out.println(
                        "\n========== DEBIT CARD PAYMENT ==========\n"
                );

                System.out.print(
                        "Enter Card Number : "
                );

                String cardNumber =
                        scanner.nextLine()
                                .trim();

                if (!cardNumber.matches("\\d{16}")) {

                    System.out.println(
                            "Invalid Card Number. "
                                    + "Card number must contain 16 digits."
                    );

                    return;
                }

                System.out.print(
                        "Enter Expiry (MM/YY) : "
                );

                String expiry =
                        scanner.nextLine()
                                .trim();

                System.out.print(
                        "Enter CVV : "
                );

                String cvv =
                        scanner.nextLine()
                                .trim();

                if (!cvv.matches("\\d{3}")) {

                    System.out.println(
                            "Invalid CVV. CVV must contain 3 digits."
                    );

                    return;
                }

                System.out.println(
                        "\n----------------------------------------"
                );

                System.out.printf(
                        "Amount       : ₹%.2f%n",
                        selectedInvoice.getTotalAmount()
                );

                System.out.println(
                        "----------------------------------------"
                );

                System.out.println(
                        "\n1. PAY"
                );

                System.out.println(
                        "2. CANCEL"
                );

                System.out.print(
                        "\nEnter Choice : "
                );

                String payChoice =
                        scanner.nextLine()
                                .trim();

                if (!payChoice.equals("1")) {

                    System.out.println(
                            "\nPayment Cancelled."
                    );

                    return;
                }

                /*
                 * =========================================
                 * CARD PIN
                 * =========================================
                 */

                System.out.print(
                        "\nEnter 4-Digit Card PIN : "
                );

                String cardPin =
                        scanner.nextLine()
                                .trim();

                if (!cardPin.matches("\\d{4}")) {

                    System.out.println(
                            "Invalid PIN. "
                                    + "PIN must contain exactly 4 digits."
                    );

                    return;
                }

                System.out.println(
                        "\nProcessing Debit Card Payment..."
                );
            }


            /*
             * =========================================
             * INVALID PAYMENT METHOD
             * =========================================
             */

            else {

                System.out.println(
                        "Invalid Payment Method."
                );

                return;
            }


            /*
             * =========================================
             * PROCESS PAYMENT
             * =========================================
             */

            payInvoice(
                    selectedInvoice.getInvoiceId(),
                    paymentMethod,
                    session
            );

            session.commit();
        } catch (OperationFailedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {

            if (session != null) {

                session.close();

            }

        }
    }
}