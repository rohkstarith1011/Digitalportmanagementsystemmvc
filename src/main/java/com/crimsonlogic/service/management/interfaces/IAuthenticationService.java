package com.crimsonlogic.service.management.interfaces;



/**
 * Defines authentication operations required by the web application.
 *
 * <p>The interface provides a common authentication contract for
 * all supported user roles.</p>
 */
public interface IAuthenticationService {

    /**
     * Authenticates a user using the supplied credentials and role.
     *
     * @param email email address supplied during login
     * @param password password supplied during login
     * @param role role selected during login
     * @return authenticated user when the credentials are valid;
     *         otherwise null
     */
    Object authenticate(
            String email,
            String password,
            String role
    );
}
