/**
 * 12/04/2026   Class created
 */

package com.ars.vmt.DTO.ControllerDTO.Vehicle;

import com.ars.vmt.DTO.RepositoryDTO.VehicleDTO;

import java.util.List;

public class VehiclePostResponse {

    private boolean posted;
    private List<VehicleDTO> vehicleList;

    public VehiclePostResponse(boolean posted, List<VehicleDTO> vehicleList) {
        this.posted = posted;
        this.vehicleList = vehicleList;
    }

    public VehiclePostResponse() {
        this.posted = false;
        this.vehicleList = null;
    }

    public boolean getPosted() {
        return this.posted;
    }

    public List<VehicleDTO> getVehicleList() {
        return this.vehicleList;
    }

    public void setPosted(boolean posted) {
        this.posted = posted;
    }

    public void setVehicleList(List<VehicleDTO> vehicleList) {
        this.vehicleList = vehicleList;
    }

}
