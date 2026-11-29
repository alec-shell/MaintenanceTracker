/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.AccountCreationDTO;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/create-account")
@CrossOrigin(origins = "http://localhost:4200")
public class AccountCreationController {

    @GetMapping("/submit")
    public ResponseEntity<Void> submitCreateAccount(@RequestBody AccountCreationDTO accDto) {
        return null;
    }

}
