/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.Registration.RegistrationRequest;
import com.ars.vmt.DTO.ControllerDTO.Registration.RegistrationResponse;
import com.ars.vmt.DTO.ServiceDTO.RegistrationServiceResult;
import com.ars.vmt.Services.CookieService;
import com.ars.vmt.Services.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConfig.REGISTER_URL)
@CrossOrigin(origins = "http://localhost:4200")
public class RegistrationController {

    private final RegistrationService registrationService;
    private final CookieService cookieService;

    public RegistrationController(RegistrationService registrationService,  CookieService cookieService) {
        this.registrationService = registrationService;
        this.cookieService = cookieService;
    }

    /**
     * POST method for the RegistrationController.
     * @param regReq RegistrationRequest
     * @return ResponseEntity<RegistrationResponse>
     */
    @PostMapping
    public ResponseEntity<RegistrationResponse> submitCreateAccount(@Valid @RequestBody RegistrationRequest regReq) {
        RegistrationServiceResult result = registrationService.registerNewUser(regReq);

        RegistrationResponse response = new RegistrationResponse(result.getMessage(), result.getAccountCreated());

        // error during account creation
        if (!result.getAccountCreated()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        // account created successfully, session failed
        if (result.getSessionId() == null) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(response);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE, cookieService.buildCookie(result.getSessionId()).toString())
                .body(response);
    }

}
