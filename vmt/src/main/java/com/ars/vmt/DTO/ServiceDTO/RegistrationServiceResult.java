/**
 * 11/30/2026 Class created.
 */

package com.ars.vmt.DTO.ServiceDTO;


public class RegistrationServiceResult {

    private String sessionId;
    private String message;
    private int affectedRows;

    public RegistrationServiceResult(String sessionId, String message, int affectedRows) {
        this.sessionId = sessionId;
        this.message = message;
        this.affectedRows = affectedRows;
    }

    public RegistrationServiceResult() {
        this.sessionId = null;
        this.message = null;
        this.affectedRows = 0;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getMessage() {
        return message;
    }

    public int getAffectedRows() {
        return affectedRows;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAffectedRows(int affectedRows) {
        this.affectedRows = affectedRows;
    }

}
