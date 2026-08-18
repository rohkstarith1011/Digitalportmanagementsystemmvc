package com.crimsonlogic.utility;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hashPassword(String password) {

        return BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());
    }

    public static boolean verifyPassword(String password,
                                         String storedHash) {

        BCrypt.Result result =
                BCrypt.verifyer()
                        .verify(password.toCharArray(), storedHash);

        return result.verified;
    }
}