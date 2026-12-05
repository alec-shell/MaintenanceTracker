/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.Services;

import com.ars.vmt.DTO.ControllerDTO.Vehicle.VehiclePostResponse;
import com.ars.vmt.DTO.RepositoryDTO.VehicleDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    public List<VehicleDTO> getVehicleList(String arg, Long userId) {
        //TODO
        return null;
    }

    public VehiclePostResponse addVehicle(@Valid VehicleDTO vehicleDTO, Long userId) {
        //TODO
        return null;
    }

}
