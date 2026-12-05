/**
 * 12/04/2026 Class created
 */

package com.ars.vmt.DTO.ControllerDTO.Login;

public class LoginResponse {

    private String message;
    private boolean isValidLogin;

    public LoginResponse(String message, boolean isValidLogin) {
        this.message = message;
        this.isValidLogin = isValidLogin;
    }

    public LoginResponse() {
        this.isValidLogin = false;
    }

    public String getMessage() {
        return message;
    }

    public  boolean getIsValidLogin() {
        return isValidLogin;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setIsValidLogin(boolean isValidLogin) {
        this.isValidLogin = isValidLogin;
    }

}
