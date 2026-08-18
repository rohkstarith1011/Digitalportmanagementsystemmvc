package com.crimsonlogic.service.management.interfaces;



/**
 * Defines additional administrative operations that are not part of
 * the standard Manageable CRUD contract.
 *
 * <p>The interface provides the contract for administrative analytics,
 * dashboard, and reporting operations.</p>
 */
public interface IAdminManagement {

    /**
     * Generates shipment-related analytics for administrative review.
     */
    void shipmentAnalytics();

    /**
     * Generates cargo-related analytics for administrative review.
     */
    void cargoAnalytics();

    /**
     * Generates container-related analytics for administrative review.
     */
    void containerAnalytics();

    /**
     * Generates vessel schedule analytics for administrative review.
     */
    void vesselScheduleAnalytics();

    /**
     * Generates berth-related analytics for administrative review.
     */
    void berthAnalytics();

    /**
     * Generates invoice-related analytics for administrative review.
     */
    void invoiceAnalytics();

    /**
     * Generates customs clearance analytics for administrative review.
     */
    void customsAnalytics();

    /**
     * Generates revenue analytics grouped by destination.
     */
    void destinationRevenueAnalytics();

    /**
     * Displays the administrative dashboard.
     */
    void dashboard();

    /**
     * Provides the administrative analytics menu and operations.
     */
    void analytics();
}