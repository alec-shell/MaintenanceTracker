/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.RegistrationRequest;
import com.ars.vmt.DTO.ServiceDTO.RegistrationServiceResult;
import com.ars.vmt.Services.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/create-account")
@CrossOrigin(origins = "http://localhost:4200")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<String> submitCreateAccount(@Valid @RequestBody RegistrationRequest regReq) {
        RegistrationServiceResult result = registrationService.registerNewUser(regReq);

        //TODO return bad request responses/messages
        //TODO return cookie/message on good responses
        return null;
    }

}
