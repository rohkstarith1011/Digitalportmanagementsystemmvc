package com.crimsonlogic.authorization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Controls access to protected MVC endpoints based on the role
 * stored in the authenticated user's HTTP session.
 *
 * <p>Unauthenticated users are redirected to the login page,
 * while authenticated users are allowed to access only the
 * endpoints permitted for their assigned role.</p>
 */
public class RoleInterceptor implements HandlerInterceptor {

    /**
     * Validates the user's authentication state and role before
     * allowing the requested controller method to execute.
     *
     * @param request current HTTP request
     * @param response current HTTP response
     * @param handler handler selected by Spring MVC
     * @return true when the request is permitted; false when access
     *         is denied or the user is redirected
     * @throws Exception when request processing encounters an error
     */
    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler)
            throws Exception {

        String contextPath = request.getContextPath();

        String requestURI = request.getRequestURI();

        String path =
                requestURI.substring(contextPath.length());


        /*
         * Login must remain accessible without authentication.
         */
        if (path.equals("/login")) {
            return true;
        }


        /*
         * Allow static resources to pass through the interceptor.
         */
        if (path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/images/")) {

            return true;
        }


        HttpSession session =
                request.getSession(false);


        /*
         * No session or authenticated user means the request
         * originated from an unauthenticated user.
         */
        if (session == null
                || session.getAttribute("USER") == null) {

            response.sendRedirect(
                    contextPath + "/login");

            return false;
        }


        String role =
                (String) session.getAttribute("ROLE");


        /*
         * A valid authenticated session must also contain a role.
         */
        if (role == null) {

            session.invalidate();

            response.sendRedirect(
                    contextPath + "/login");

            return false;
        }


        /*
         * Validate access according to the role-specific URL.
         */

        if (path.startsWith("/admin/")
                && !"ADMIN".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return false;
        }


        if (path.startsWith("/port-manager/")
                && !"PORT_MANAGER".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return false;
        }


        if (path.startsWith("/yard-operator/")
                && !"YARD_OPERATOR".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return false;
        }


        if (path.startsWith("/customs-officer/")
                && !"CUSTOMS_OFFICER".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return false;
        }


        if (path.startsWith("/customer/")
                && !"CUSTOMER".equals(role)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return false;
        }


        return true;
    }
}