/**
 * 11/23/2026   Class created
 */

package com.ars.vmt.DTO.RepositoryDTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.sql.Date;

public class VehicleDTO {
    private long vehId;
    private long userId;
    @Min(value = 1800)
    @Max(value = 3000)
    private int year;
    private String vin;
    @NotBlank
    private String make;
    @NotBlank
    private String model;
    @NotBlank
    private String color;
    private Date purchaseDate;
    private Date soldDate;

    public VehicleDTO(long vehId, long userId, int year, String vin, String make, String model,
                      String color, Date purchaseDate, Date soldDate) {
        this.vehId = vehId;
        this.userId = userId;
        this.year = year;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.color = color;
        this.purchaseDate = purchaseDate;
        this.soldDate = soldDate;
    }

    public VehicleDTO() {
        vehId = -1;
        userId = -1;
        year = -1;
        vin = null;
        make = null;
        model = null;
        color = null;
        purchaseDate = null;
        soldDate = null;
    }

    public void setVehId(long vehId) {
        this.vehId = vehId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setSoldDate(Date soldDate) {
        this.soldDate = soldDate;
    }

    public long getVehId() {
        return vehId;
    }

    public long getUserId() {
        return userId;
    }

    public int getYear() {
        return year;
    }

    public String getVin() {
        return vin;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public Date getSoldDate() {
        return soldDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Vehicle ID: "); sb.append(this.vehId);
        sb.append("\nUser ID: "); sb.append(this.userId);
        sb.append("\nYear: "); sb.append(this.year);
        sb.append("\nVin: "); sb.append(this.vin);
        sb.append("\nMake: "); sb.append(this.make);
        sb.append("\nModel: "); sb.append(this.model);
        sb.append("\nColor: "); sb.append(this.color);
        sb.append("\nPurchase Date: "); sb.append(this.purchaseDate);
        sb.append("\nSale Date: "); sb.append(this.soldDate);

        return sb.toString();
    }

}
