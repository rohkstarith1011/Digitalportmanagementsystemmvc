package com.crimsonlogic.dao;

import com.crimsonlogic.model.compositionclasses.administration.Invoice;

import java.util.List;

public interface InvoiceDAO {

    int addInvoice(Invoice invoice);

    int updateInvoice(Invoice invoice);

    Invoice getInvoiceById(String invoiceId);

    Invoice getInvoiceByShipmentId(String shipmentId);

    List<Invoice> getAllInvoices();

}