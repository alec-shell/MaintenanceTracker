/**
 * 12/04/2026   Class created
 */

package com.ars.vmt.DTO.ControllerDTO.Vehicle;

import com.ars.vmt.DTO.RepositoryDTO.VehicleDTO;


public class VehiclePostResponse {

    private boolean posted;
    private VehicleDTO vehicle;

    public VehiclePostResponse(boolean posted, VehicleDTO vehicle) {
        this.posted = posted;
        this.vehicle = vehicle;
    }

    public VehiclePostResponse() {
        this.posted = false;
        this.vehicle = null;
    }

    public boolean getPosted() {
        return this.posted;
    }

    public VehicleDTO getVehicleList() {
        return this.vehicle;
    }

    public void setPosted(boolean posted) {
        this.posted = posted;
    }

    public void setVehicleList(VehicleDTO vehicle) {
        this.vehicle = vehicle;
    }

}
