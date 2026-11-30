/**
 * 11/30/2026 Class created.
 */

package com.ars.vmt.DTO.ServiceDTO;


public class RegistrationServiceResult {

    private String sessionId;
    private String message;
    private boolean accountCreated;

    public RegistrationServiceResult(String sessionId, String message, boolean accountCreated) {
        this.sessionId = sessionId;
        this.message = message;
        this.accountCreated = accountCreated;
    }

    public RegistrationServiceResult() {
        this.sessionId = null;
        this.message = null;
        this.accountCreated = false;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getMessage() {
        return message;
    }

    public boolean getAccountCreated() {
        return accountCreated;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAccountCreated(boolean accountCreated) {
        this.accountCreated = accountCreated;
    }

}
