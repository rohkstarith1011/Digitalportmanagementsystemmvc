package com.crimsonlogic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crimsonlogic.dao.YardDAO;
import com.crimsonlogic.exception.InvalidDataException;
import com.crimsonlogic.exception.OperationFailedException;
import com.crimsonlogic.exception.UserNotFoundException;
import com.crimsonlogic.model.implementationclasses.user.YardOperator;
import com.crimsonlogic.service.management.implementation.YardOperatorManagement;

@Controller
@RequestMapping("/admin/yard-operators")
public class YardOperatorController {

    private final YardOperatorManagement yardOperatorManagement;
    private final YardDAO yardDAO;



    public YardOperatorController(
            YardOperatorManagement yardOperatorManagement,
            YardDAO yardDAO) {

        this.yardOperatorManagement =
                yardOperatorManagement;

        this.yardDAO = yardDAO;
    }


    // ============================================================
    // VIEW ALL
    // ============================================================

    @GetMapping
    public String viewAllYardOperators(
            Model model) {

        model.addAttribute(
                "yardOperators",
                yardOperatorManagement
                        .viewAllEntities());

        return "admin/yard-operators";
    }


    // ============================================================
    // SHOW ADD FORM
    // ============================================================

    @GetMapping("/add")
    public String showAddYardOperatorForm(
            Model model) {

        model.addAttribute(
                "yardOperator",
                new YardOperator());

        model.addAttribute(
                "yards",
                yardDAO.getAllYards());

        return "admin/add-yard-operator";
    }


    // ============================================================
    // CREATE
    // ============================================================

    @PostMapping
    public String addYardOperator(
            @ModelAttribute YardOperator yardOperator,
            Model model) {

        try {

            yardOperatorManagement
                    .createEntity(yardOperator);

            return "redirect:/admin/yard-operators";

        } catch (InvalidDataException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());
        }


        model.addAttribute(
                "yards",
                yardDAO.getAllYards());

        return "admin/add-yard-operator";
    }


    // ============================================================
    // VIEW INDIVIDUAL
    // ============================================================

    @GetMapping("/view")
    public String viewYardOperator(
            @RequestParam("id") String yardOperatorId,
            Model model) {

        try {

            YardOperator yardOperator =
                    yardOperatorManagement
                            .viewEntityById(
                                    yardOperatorId);

            model.addAttribute(
                    "yardOperator",
                    yardOperator);

            return "admin/view-yard-operator";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/yard-operators";
        }
    }


    // ============================================================
    // SHOW EDIT FORM
    // ============================================================

    @GetMapping("/edit")
    public String showEditYardOperatorForm(
            @RequestParam("id") String yardOperatorId,
            Model model) {

        try {

            YardOperator yardOperator =
                    yardOperatorManagement
                            .viewEntityById(
                                    yardOperatorId);

            model.addAttribute(
                    "yardOperator",
                    yardOperator);

            model.addAttribute(
                    "yards",
                    yardDAO.getAllYards());

            return "admin/edit-yard-operator";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/yard-operators";
        }
    }


    // ============================================================
    // UPDATE
    // ============================================================

    @PostMapping("/update")
    public String updateYardOperator(
            @ModelAttribute YardOperator yardOperator,
            Model model) {

        try {

            yardOperatorManagement
                    .updateEntity(yardOperator);

            return "redirect:/admin/yard-operators";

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


        model.addAttribute(
                "yards",
                yardDAO.getAllYards());

        return "admin/edit-yard-operator";
    }


    // ============================================================
    // SOFT DELETE
    // ============================================================

    @PostMapping("/delete")
    public String deleteYardOperator(
            @RequestParam("id") String yardOperatorId,
            Model model) {

        try {

            yardOperatorManagement
                    .deleteEntity(yardOperatorId);

            return "redirect:/admin/yard-operators";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

        } catch (OperationFailedException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());
        }

        return "redirect:/admin/yard-operators";
    }


    // ============================================================
    // SHOW REASSIGN YARD FORM
    // ============================================================

    @GetMapping("/reassign")
    public String showReassignYardForm(
            @RequestParam("id") String yardOperatorId,
            Model model) {

        try {

            YardOperator yardOperator =
                    yardOperatorManagement
                            .viewEntityById(
                                    yardOperatorId);

            model.addAttribute(
                    "yardOperator",
                    yardOperator);

            model.addAttribute(
                    "yards",
                    yardDAO.getAllYards());

            return "admin/reassign-yard";

        } catch (UserNotFoundException exception) {

            model.addAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/yard-operators";
        }
    }


    // ============================================================
    // REASSIGN YARD
    // ============================================================

    @PostMapping("/reassign")
    public String reassignYard(
            @RequestParam("yardOperatorId")
            String yardOperatorId,

            @RequestParam("newYardId")
            String newYardId,

            Model model) {

        try {

            yardOperatorManagement
                    .reAssignYard(
                            yardOperatorId,
                            newYardId);

            return "redirect:/admin/yard-operators";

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


        YardOperator yardOperator =
                yardOperatorManagement
                        .viewEntityById(
                                yardOperatorId);

        model.addAttribute(
                "yardOperator",
                yardOperator);

        model.addAttribute(
                "yards",
                yardDAO.getAllYards());

        return "admin/reassign-yard";
    }
}