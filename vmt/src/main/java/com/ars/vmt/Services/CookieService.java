/**
 * 11/30/2026 Class created
 */

package com.ars.vmt.Services;

import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class CookieService {

    public static final String COOKIE_NAME = "SessionId";
    public static final Duration COOKIE_DURATION = Duration.ofHours(8);

    /**
     * Builds the ResponseCookie for registration and login
     * @param sessionId String
     * @return ResponseCookie
     */
    public ResponseCookie buildCookie(String sessionId) {

        return ResponseCookie.from(COOKIE_NAME, sessionId)
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(COOKIE_DURATION)
                .sameSite("lax")
                .build();
    }

}
