/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Services;

import com.ars.vmt.DTO.ControllerDTO.Registration.RegistrationRequest;
import com.ars.vmt.DTO.RepositoryDTO.SessionDTO;
import com.ars.vmt.DTO.RepositoryDTO.UserDTO;
import com.ars.vmt.DTO.ServiceDTO.RegistrationServiceResult;
import com.ars.vmt.Repositories.RegistrationDAO;
import com.ars.vmt.Repositories.SessionDAO;
import com.ars.vmt.Repositories.UserDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.sql.Date;
import java.time.Instant;
import java.time.LocalDate;

@Service
public class RegistrationService {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);
    private final RegistrationDAO registrationDAO;
    private final UserDAO userDAO;
    private final SessionDAO sessionDAO;

    public RegistrationService(RegistrationDAO registrationDAO, UserDAO userDAO, SessionDAO sessionDAO) {
        this.registrationDAO = registrationDAO;
        this.userDAO = userDAO;
        this.sessionDAO = sessionDAO;
    }


    public RegistrationServiceResult registerNewUser(RegistrationRequest registrationRequest) {
        logger.debug("RegistrationService.registerNewUser");
        RegistrationServiceResult registrationServiceResult = new RegistrationServiceResult();

        try {
            // if email is already registered
            if (registrationDAO.getEmailExists(registrationRequest.getEmail())) {
                registrationServiceResult.setMessage("Email already exists!");
                return registrationServiceResult;
            }
            // email not already registered
            UserDTO userDTO = new UserDTO();
            userDTO.setEmail(registrationRequest.getEmail());
            userDTO.setFirstName(registrationRequest.getFirstNm());
            userDTO.setLastName(registrationRequest.getLastNm());
            userDTO.setJoinDt(Date.valueOf(LocalDate.now()));
            String passHash = SecurityUtility.encodePassword(registrationRequest.getPassword());
            // insert new user and get auto-generated userId
            long userId = userDAO.insertUserRcd(userDTO, passHash);

            // insert failed
            if (userId == -1) {
                registrationServiceResult.setMessage("User creation failed! Please try again.");
                return registrationServiceResult;
            }
            // member successfully created
            registrationServiceResult.setAccountCreated(true);

            Instant sessionInit = Instant.now();

            SessionDTO sessionDTO = new SessionDTO(SecurityUtility.generateSessionId(), userId,
                    sessionInit, sessionInit, sessionInit.plus(CookieService.COOKIE_DURATION));

            // insert session
            int rows = sessionDAO.insertSession(sessionDTO);

            // account creation successful, but session creation failed
            if (rows < 1) {
                registrationServiceResult.setMessage("Account creation succeeded, but login failed. Please try logging in.");
                return registrationServiceResult;
            }

            // user successfully created and session started
            registrationServiceResult.setSessionId(sessionDTO.getSessionId());
            registrationServiceResult.setMessage("Account created successfully. Welcome!");
        } catch (SQLException e) {
            logger.error("registerNewUser SQLException for {}",  registrationRequest.getEmail(), e);
            registrationServiceResult.setMessage("An unexpected error occurred.  Please try again.");

            return  registrationServiceResult;
        }

        return registrationServiceResult;
    }

}
