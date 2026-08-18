package com.crimsonlogic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Handles web requests related to the Administrator module.
 *
 * <p>The controller provides navigation to the Administrator
 * dashboard and acts as the entry point for administrator-specific
 * web operations.</p>
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    /**
     * Displays the Administrator dashboard.
     *
     * @return logical view name of the Administrator dashboard
     */
    @GetMapping("/dashboard")
    public String dashboard() {

        return "admin/dashboard";
    }
}