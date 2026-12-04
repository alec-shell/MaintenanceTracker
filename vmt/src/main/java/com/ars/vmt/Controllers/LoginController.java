/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.LoginRequest;
import com.ars.vmt.DTO.ControllerDTO.LoginResponse;
import com.ars.vmt.DTO.ServiceDTO.LoginServiceResult;
import com.ars.vmt.Services.LoginService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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


    @PostMapping
    public ResponseEntity<LoginResponse> login(@Valid @RequestParam LoginRequest loginRequest) {
        logger.debug("LoginController.login");

        LoginServiceResult loginServiceResult = loginService.login(loginRequest);

        //TODO Handle response per loginServiceResult success value.

        return null;
    }


}
