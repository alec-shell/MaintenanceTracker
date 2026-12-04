/**
 * 11/30/2026 Class created.
 */

package com.ars.vmt.Services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.SecureRandom;
import java.util.Base64;

public class SecurityUtility {

    public static final String COOKIE_USER_ID = "userId";

    private static final PasswordEncoder passwordEncoder =  new BCryptPasswordEncoder();
    private static final SecureRandom secureRandom = new SecureRandom();
    private static final Base64.Encoder base64Encoder = Base64.getUrlEncoder().withoutPadding();

    public static String encodePassword(String password){
        return passwordEncoder.encode(password);
    }

    public static boolean comparePasswords(String sent,  String stored) {
        return  passwordEncoder.matches(sent, stored);
    }

    public static String generateSessionId() {
        byte[] randomBytes = new byte[24];
        secureRandom.nextBytes(randomBytes);
        return base64Encoder.encodeToString(randomBytes);
    }

}
