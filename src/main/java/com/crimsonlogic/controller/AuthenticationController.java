package com.crimsonlogic.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crimsonlogic.service.management.interfaces.IAuthenticationService;



/**
 * Handles web-based authentication and session management.
 *
 * <p>The controller receives login requests from the web interface,
 * delegates authentication to the authentication service, and
 * redirects authenticated users to the dashboard associated
 * with their role.</p>
 */
@Controller
public class AuthenticationController {

    private final IAuthenticationService authenticationService;

    /**
     * Creates an authentication controller with the required
     * authentication service.
     *
     * @param authenticationService service used to authenticate users
     */
    public AuthenticationController(
            IAuthenticationService authenticationService) {

        this.authenticationService = authenticationService;
    }

    /**
     * Displays the login page.
     *
     * @return logical view name of the login page
     */
    @GetMapping("/login")
    public String showLoginPage() {

        return "login";
    }

    /**
     * Processes the submitted login credentials.
     *
     * <p>When authentication succeeds, the authenticated user and
     * selected role are stored in the HTTP session before redirecting
     * the user to the appropriate role-specific dashboard.</p>
     *
     * @param email email address supplied during login
     * @param password password supplied during login
     * @param role role selected during login
     * @param session HTTP session used to maintain authenticated user state
     * @return redirect path based on authentication result and user role
     */
    @PostMapping("/login")
    public String login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("role") String role,
            HttpSession session) {

        Object authenticatedUser =
                authenticationService.authenticate(
                        email,
                        password,
                        role);

        if (authenticatedUser == null) {

            return "redirect:/login?error=true";
        }

        session.setAttribute(
                "USER",
                authenticatedUser);

        session.setAttribute(
                "ROLE",
                role);

        switch (role) {

            case "ADMIN":
                return "redirect:/admin/dashboard";

            case "PORT_MANAGER":
                return "redirect:/port-manager/dashboard";

            case "YARD_OPERATOR":
                return "redirect:/yard-operator/dashboard";

            case "CUSTOMS_OFFICER":
                return "redirect:/customs-officer/dashboard";

            case "CUSTOMER":
                return "redirect:/customer/dashboard";

            default:
                session.invalidate();
                return "redirect:/login?error=true";
        }
    }

    /**
     * Terminates the current authenticated session and redirects
     * the user to the login page.
     *
     * @param session current HTTP session
     * @return redirect path to the login page
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login?logout=true";
    }
}