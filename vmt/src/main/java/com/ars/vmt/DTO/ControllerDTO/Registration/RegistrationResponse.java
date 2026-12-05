package com.ars.vmt.DTO.ControllerDTO.Registration;

public class RegistrationResponse {

    private String message;
    private boolean accountCreated;

    public RegistrationResponse(String message, boolean accountCreated) {
        this.message = message;
        this.accountCreated = accountCreated;
    }

    public void getMessage() {
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isAccountCreated() {
        return accountCreated;
    }
    public void setAccountCreated(boolean accountCreated) {
        this.accountCreated = accountCreated;
    }

}
