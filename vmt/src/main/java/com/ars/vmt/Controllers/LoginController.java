/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(MappingConfig.LOGIN_URL)
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

}
