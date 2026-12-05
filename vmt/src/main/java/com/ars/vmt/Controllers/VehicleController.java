/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Controllers;

import com.ars.vmt.DTO.ControllerDTO.Vehicle.VehiclePostResponse;
import com.ars.vmt.DTO.RepositoryDTO.VehicleDTO;
import com.ars.vmt.Services.SecurityUtility;
import com.ars.vmt.Services.VehicleService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(MappingConfig.VEHICLE_URL)
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

    private static final Logger logger = LoggerFactory.getLogger(VehicleController.class);
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    /**
     * GET method for VehicleController
     * @param type String
     * @param userId long
     * @return ResponseEntity<List<VehicleDTO>>
     */
    @GetMapping
    public ResponseEntity<List<VehicleDTO>> getVehicles(@RequestParam String type,
                                                        @RequestAttribute(SecurityUtility.COOKIE_USER_ID) Long userId) {
        logger.debug("VehicleController.getVehicles: type = {}", type);

        List<VehicleDTO> vehicleList = vehicleService.getVehicleList(type, userId);

        if (vehicleList == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(vehicleList);
    }

    /**
     * POST method for VehicleController
     * @param vehicleDTO VehicleDTO
     * @param userId long
     * @return ResponseEntity<VehiclePostResponse>
     */
    @PostMapping
    public ResponseEntity<VehiclePostResponse> addVehicle(@RequestBody @Valid VehicleDTO vehicleDTO,
                                          @RequestAttribute(SecurityUtility.COOKIE_USER_ID) Long userId) {
        logger.debug("VehicleController.addVehicle");

        VehiclePostResponse response = vehicleService.addVehicle(vehicleDTO, userId);

        if (!response.getPosted()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    @PutMapping
    public void updateVehicle(@RequestBody @Valid VehicleDTO vehicleDTO,
                              @RequestAttribute(SecurityUtility.COOKIE_USER_ID) long userId) {
        logger.debug("VehicleController.updateVehicle");

        //TODO
    }

    @DeleteMapping
    public void deleteVehicle(@RequestParam long vehicleId,
                              @RequestAttribute(SecurityUtility.COOKIE_USER_ID) long userId) {
        logger.debug("VehicleController.updateVehicle");

        //TODO
    }

}
