package com.crimsonlogic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.crimsonlogic.dao.PortDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.implementationclasses.user.PortManager;
import com.crimsonlogic.service.management.implementation.PortManagerManagement;

@Controller
@RequestMapping("/admin/port-managers")
public class PortManagerController {

    private final PortManagerManagement portManagerManagement;
    private final PortDAO portDAO;

  
   
    public PortManagerController(
            PortManagerManagement portManagerManagement,
            PortDAO portDAO) {

        this.portManagerManagement =
                portManagerManagement;

        this.portDAO = portDAO;
    }
    

    // ============================================================
    // VIEW ALL
    // ============================================================

    @GetMapping
    public String viewAllPortManagers(Model model) {

        model.addAttribute(
                "portManagers",
                portManagerManagement.viewAllEntities());

        return "admin/port-managers";
    }


    // ============================================================
    // SHOW ADD FORM
    // ============================================================

    @GetMapping("/add")
    public String showAddPortManagerForm(
            Model model) {

        model.addAttribute(
                "portManager",
                new PortManager());

        model.addAttribute(
                "ports",
                portDAO.getAllPorts());

        return "admin/add-port-manager";
    }


    // ============================================================
    // CREATE
    // ============================================================

    @PostMapping
    public String addPortManager(
            @ModelAttribute PortManager portManager,
            Model model) {

        try {

            portManagerManagement.createEntity(
                    portManager);

            return "redirect:/admin/port-managers";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/add-port-manager";

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/add-port-manager";
        }
    }


    // ============================================================
    // VIEW INDIVIDUAL
    // ============================================================

    @GetMapping("/view")
    public String viewPortManager(
            @RequestParam("id") String portManagerId,
            Model model) {

        try {

            PortManager portManager =
                    portManagerManagement
                            .viewEntityById(portManagerId);

            model.addAttribute(
                    "portManager",
                    portManager);

            return "admin/view-port-manager";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/port-managers";
        }
    }


    // ============================================================
    // SHOW EDIT FORM
    // ============================================================

    @GetMapping("/edit")
    public String showEditPortManagerForm(
            @RequestParam("id") String portManagerId,
            Model model) {

        try {

            PortManager portManager =
                    portManagerManagement
                            .viewEntityById(portManagerId);

            model.addAttribute(
                    "portManager",
                    portManager);

            model.addAttribute(
                    "ports",
                    portDAO.getAllPorts());

            return "admin/edit-port-manager";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/port-managers";
        }
    }


    // ============================================================
    // UPDATE
    // ============================================================

    @PostMapping("/update")
    public String updatePortManager(
            @ModelAttribute PortManager portManager,
            Model model) {

        try {

            portManagerManagement.updateEntity(
                    portManager);

            return "redirect:/admin/port-managers";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-port-manager";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-port-manager";

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "admin/edit-port-manager";
        }
    }


    // ============================================================
    // SOFT DELETE
    // ============================================================

    @PostMapping("/delete")
    public String deletePortManager(
            @RequestParam("id") String portManagerId,
            Model model) {

        try {

            portManagerManagement.deleteEntity(
                    portManagerId);

            return "redirect:/admin/port-managers";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/port-managers";

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/port-managers";
        }
    }
    
    @PostMapping("/reassign")
    public String reassignPort(
            @RequestParam("portManagerId") String portManagerId,
            @RequestParam("newPortId") String newPortId,
            Model model) {

        try {

            portManagerManagement.reAssignPort(
                    portManagerId,
                    newPortId);

            return "redirect:/admin/port-managers";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());
        }


        /*
         * Reload data if reassignment fails.
         */
        PortManager portManager =
                portManagerManagement
                        .viewEntityById(portManagerId);

        model.addAttribute(
                "portManager",
                portManager);

        model.addAttribute(
                "ports",
                portDAO.getAllPorts());

        return "admin/reassign-port";
    }
    
    @GetMapping("/reassign")
    public String showReassignPortForm(
            @RequestParam("id") String portManagerId,
            Model model) {

        try {

            PortManager portManager =
                    portManagerManagement
                            .viewEntityById(portManagerId);

            model.addAttribute(
                    "portManager",
                    portManager);

            model.addAttribute(
                    "ports",
                    portDAO.getAllPorts());

            return "admin/reassign-port";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/port-managers";
        }
    }
}