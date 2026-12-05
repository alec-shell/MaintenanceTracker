/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Services;

import com.ars.vmt.DTO.ControllerDTO.Login.LoginRequest;
import com.ars.vmt.DTO.RepositoryDTO.LoginDTO;
import com.ars.vmt.DTO.ServiceDTO.LoginServiceResult;
import com.ars.vmt.Repositories.LoginDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class LoginService {

    private static final Logger logger =  LoggerFactory.getLogger(LoginService.class);

    private final CookieService cookieService;
    private final LoginDAO loginDAO;


    public LoginService(CookieService cookieService, LoginDAO loginDAO) {
        this.cookieService =  cookieService;
        this.loginDAO = loginDAO;
    }


    /**
     * Handles the login process.
     * @param loginRequest LoginRequest
     * @return LoginServiceResult
     */
    public LoginServiceResult login(LoginRequest loginRequest) {
        logger.debug("LoginService.login");

        LoginServiceResult loginServiceResult = new LoginServiceResult();

        try {
            LoginDTO loginDTO = loginDAO.getUserByEmail(loginRequest.getEmail());

            if (loginDTO != null &&
                    SecurityUtility.comparePasswords(loginRequest.getPassword(), loginDTO.getPassword())) {

                loginServiceResult.setCookie(cookieService.buildCookie(SecurityUtility.generateSessionId()));
                loginServiceResult.setMessage("Login successful. Welcome back!");
                loginServiceResult.setLoginSuccessful(true);
            } else {
                loginServiceResult.setMessage("Invalid email or password.");
                loginServiceResult.setLoginSuccessful(false);
            }
        } catch (SQLException e) {
            logger.error("LoginService.login SQLException", e);

            loginServiceResult.setMessage("An unexpected error occurred. Please try again.");
            loginServiceResult.setLoginSuccessful(false);
            loginServiceResult.setHasError(true);

            return loginServiceResult;
        }

        return loginServiceResult;
    }

}
