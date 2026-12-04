/**
 * 11/30/2026 Class created
 */

package com.ars.vmt.Services;

import com.ars.vmt.DTO.RepositoryDTO.SessionDTO;
import com.ars.vmt.DTO.ServiceDTO.CookieServiceResult;
import com.ars.vmt.Repositories.SessionDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;

@Service
public class CookieService {

    public static final String COOKIE_NAME = "SessionId";
    public static final Duration COOKIE_DURATION = Duration.ofHours(8);
    public static final Duration COOKIE_TIMEOUT = Duration.ofMinutes(30);

    private static final Logger logger = LoggerFactory.getLogger(CookieService.class);
    private final SessionDAO sessionDAO;

    public CookieService(SessionDAO sessionDAO) {
        this.sessionDAO = sessionDAO;
    }

    /**
     * Builds the ResponseCookie for registration and login
     *
     * @param sessionId String
     * @return ResponseCookie
     */
    public ResponseCookie buildCookie(String sessionId) {
        logger.debug("CookieService.buildCookie: sessionId=");

        return ResponseCookie.from(COOKIE_NAME, sessionId)
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(COOKIE_DURATION)
                .sameSite("lax")
                .build();
    }

    /**
     * Validate the current user session.
     * @param sessionId String
     * @return CookieServiceResult
     */
    public CookieServiceResult validateCookie(String sessionId) {
        logger.debug("CookieService.validateCookie: sessionId");

        CookieServiceResult result = new CookieServiceResult();

        try {
            SessionDTO sessionDTO = sessionDAO.getSesDtoBySesId(sessionId);

            if (sessionDTO == null) {
                result.setMessage("Please log in.");
            } else {
                if (isSessionTimedOut(sessionDTO)) {
                    result.setMessage("Your session has expired.");
                } else {
                    result.setUserId(sessionDTO.getUserId());
                    result.setIsValid(true);
                    updateSessionLastActiveTs(sessionDTO);
                }
            }
        } catch (SQLException e) {
            logger.error("CookieService.validateCookie SQLException", e);
            result.setMessage("An error has occurred.");
            return result;
        }

        return result;
    }

    /**
     * Validates the current user session based on idle time between requests and the session's expiration timestamp
     * @param sessionDTO SessionDTO
     * @return boolean
     */
    private boolean isSessionTimedOut(SessionDTO sessionDTO) {
        logger.debug("CookieService.isCookieTimedOut");

        Instant now = Instant.now();

        Instant finalExp = sessionDTO.getExpTs();
        Instant inactivityExp = sessionDTO.getLastActTs().plus(COOKIE_TIMEOUT);

        return now.isAfter(finalExp) || now.isAfter(inactivityExp);
    }

    /**
     * Update the last active timestamp record for the current session.
     * @param sessionDTO SessionDTO
     * @throws SQLException
     */
    private void updateSessionLastActiveTs(SessionDTO sessionDTO) throws SQLException {
        logger.debug("CookieService.updateSessionLastActiveTs");

        Duration elapsedTime = Duration.between(sessionDTO.getLastActTs(), Instant.now());

        if (!elapsedTime.minusMinutes(10).isNegative()) {
            sessionDTO.setLastActTs(Instant.now());

            sessionDAO.updateLastActTs(sessionDTO);
        }
    }

}
