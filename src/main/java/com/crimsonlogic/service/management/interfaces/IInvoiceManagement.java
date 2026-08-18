package com.crimsonlogic.service.management.interfaces;



import org.apache.ibatis.session.SqlSession;

import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.model.compositionclasses.logistics.Shipment;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.model.enums.PaymentMethod;

/**
 * Defines invoice generation, payment, and customer invoice
 * viewing operations.
 */
public interface IInvoiceManagement {

    /**
     * Generates an invoice for an eligible shipment.
     *
     * @param shipment shipment for which the invoice is generated
     * @param session active database session used for the transaction
     * @throws OperationFailedException when invoice generation fails
     */
    void generateInvoice(
            Shipment shipment,
            SqlSession session
    ) throws OperationFailedException;

    /**
     * Processes payment for an invoice using the selected payment method.
     *
     * @param invoiceId identifier of the invoice being paid
     * @param paymentMethod payment method selected by the customer
     * @param session active database session used for the transaction
     * @throws OperationFailedException when payment processing fails
     */
    void payInvoice(
            String invoiceId,
            PaymentMethod paymentMethod,
            SqlSession session
    ) throws OperationFailedException;

    /**
     * Displays invoices belonging to the specified customer.
     *
     * @param customer customer whose invoices are displayed
     */
    void viewCustomerInvoices(Customer customer);
}
