/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.Login.LoginRequest;
import com.ars.vmt.DTO.ControllerDTO.Login.LoginResponse;
import com.ars.vmt.DTO.ServiceDTO.LoginServiceResult;
import com.ars.vmt.Services.LoginService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConfig.LOGIN_URL)
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    /**
     * POST method for the LoginController
     * @param loginRequest LoginRequest
     * @return ResponseEntity<LoginResponse>
     */
    @PostMapping
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        logger.debug("LoginController.login");

        LoginServiceResult loginServiceResult = loginService.login(loginRequest);

        LoginResponse response = new LoginResponse(loginServiceResult.getMessage(),
                loginServiceResult.getLoginSuccessful());

        //Internal error
        if (loginServiceResult.getHasError()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }

        //Successful login
        if (loginServiceResult.getLoginSuccessful()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .header(HttpHeaders.SET_COOKIE, loginServiceResult.getCookie().toString())
                    .body(response);
        }

        //Unsuccessful login
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(response);

    }

}
