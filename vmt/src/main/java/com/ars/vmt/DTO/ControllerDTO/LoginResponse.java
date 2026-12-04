/**
 * 12/04/2026 Class created
 */

package com.ars.vmt.DTO.ControllerDTO;

public class LoginResponse {

    private String sessionId;
    private boolean isValidLogin;

    public LoginResponse(String sessionId, boolean isValidLogin) {
        this.sessionId = sessionId;
        this.isValidLogin = isValidLogin;
    }

    public LoginResponse() {
        this.sessionId = null;
        this.isValidLogin = false;
    }

    public String getSessionId() {
        return sessionId;
    }

    public  boolean getIsValidLogin() {
        return isValidLogin;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setIsValidLogin(boolean isValidLogin) {
        this.isValidLogin = isValidLogin;
    }

}
