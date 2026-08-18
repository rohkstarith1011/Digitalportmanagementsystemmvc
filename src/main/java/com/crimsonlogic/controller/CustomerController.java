package com.crimsonlogic.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.implementationclasses.user.Customer;
import com.crimsonlogic.service.management.interfaces.ICustomerManagement;

/**
 * Handles customer management requests for the Administrator module.
 *
 * <p>The controller delegates customer-related operations to the
 * customer management service and prepares the required data for
 * the corresponding JSP views.</p>
 */
@Controller
@RequestMapping("/admin/customers")
public class CustomerController {

    private final ICustomerManagement customerManagement;

    /**
     * Creates a customer controller with the required
     * customer management service.
     *
     * @param customerManagement service used to perform customer operations
     */
    public CustomerController(
            ICustomerManagement customerManagement) {

        this.customerManagement = customerManagement;
    }

    /**
     * Displays all registered customers.
     *
     * @param model model used to transfer customer data to the JSP view
     * @return logical view name of the customer list page
     */
    @GetMapping
    public String viewAllCustomers(Model model) {

        List<Customer> customers =
                customerManagement.viewAllEntities();

        model.addAttribute(
                "customers",
                customers);

        return "admin/customers";
    }

    /**
     * Displays the details of a specific customer.
     *
     * @param customerId identifier of the customer to display
     * @param model model used to transfer customer data to the JSP view
     * @return logical view name of the customer details page
     */
    @GetMapping("/view")
    public String viewCustomer(
            @RequestParam("id") String customerId,
            Model model) {

        Customer customer =
                customerManagement.viewEntityById(customerId);

        if (customer == null) {

            return "redirect:/admin/customers?error=notfound";
        }

        model.addAttribute(
                "customer",
                customer);

        return "admin/customer-view";
    }
    
    
    /**
     * Displays the customer registration form.
     *
     * @return customer registration page
     */
    @GetMapping("/add")
    public String showAddCustomerForm() {

        return "admin/add-customer";
    }
    
       
    
    /**
     * Displays the customer update form with the existing
     * customer details populated.
     *
     * @param customerId identifier of the customer to update
     * @param model model used to transfer customer data to the JSP
     * @return customer edit page
     */
    @GetMapping("/edit")
    public String showEditCustomerForm(
            @RequestParam("id") String customerId,
            Model model) {

        Customer customer =
                customerManagement.viewEntityById(customerId);

        if (customer == null) {

            return "redirect:/admin/customers?error=notfound";
        }

        model.addAttribute(
                "customer",
                customer);

        return "admin/edit-customer";
    }
    
    
    
    /**
     * Updates the details of an existing customer.
     *
     * @param customer customer details submitted from the edit form
     * @param model model used to display validation or operation messages
     * @return customer management page on success;
     *         otherwise the edit customer page
     */
    @PostMapping("/update")
    public String updateCustomer(
            @ModelAttribute Customer customer,
            Model model) {

        try {

            customerManagement.updateEntity(customer);

            return "redirect:/admin/customers";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-customer";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-customer";

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-customer";
        }
    }
    /**
     * Registers a new customer.
     *
     * @param customer customer details submitted from the registration form
     * @param model model used to transfer error messages to the JSP
     * @return customer management page on success;
     *         otherwise the customer registration page
     */
    @PostMapping
    public String addCustomer(
            @ModelAttribute Customer customer,
            Model model) {

        try {

            customerManagement.createEntity(customer);

            return "redirect:/admin/customers";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/add-customer";

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/add-customer";
        }
    }
    
    /**
     * Deletes a customer using the specified customer identifier.
     *
     * @param customerId identifier of the customer to delete
     * @return redirect to the customer management page
     */
    @PostMapping("/delete")
    public String deleteCustomer(
            @RequestParam("id") String customerId) {

        customerManagement.deleteEntity(customerId);

        return "redirect:/admin/customers";
    }
}